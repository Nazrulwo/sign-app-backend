package sc.se.softcodesign.authentication;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import lombok.extern.slf4j.Slf4j;

import org.apache.commons.lang3.StringUtils;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.net.MalformedURLException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

@Slf4j
public class JsonWebTokenAuthFilter extends OncePerRequestFilter {

    private final JsonWebTokenUtil jsonWebTokenUtil;
    private final HmacAuthUtil hmacAuthUtil;
    private final String springProfilesActive;

    public JsonWebTokenAuthFilter(String audienceAd, String azureValidationUrl, HmacAuthUtil hmacAuthUtil, String springProfilesActive) throws MalformedURLException {
        this.jsonWebTokenUtil = new JsonWebTokenUtil(audienceAd, azureValidationUrl);
        this.hmacAuthUtil = hmacAuthUtil;
        this.springProfilesActive = springProfilesActive;
    }

    @Override
    protected void doFilterInternal(
            HttpServletRequest request, HttpServletResponse response, FilterChain chain)
            throws AuthenticationException, ServletException, IOException {

        String authHeader = request.getHeader("Authorization");

        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            hmacAuthUtil.doFilterInternal(request, response, chain);
            return;
        }

        try {

            String token = jsonWebTokenUtil.getBearerToken(request);

            if (token != null && SecurityContextHolder.getContext().getAuthentication() == null) {
                UserFromToken userDetails = jsonWebTokenUtil.authenticate(token);

                if((springProfilesActive != null
                        && StringUtils.lowerCase(springProfilesActive).contains("prod"))
                        && !userDetails.roles().contains(Roles.ADMIN)) {
                    log.error("User is not an admin");
                    throw new BadCredentialsException("User is not an admin");
                }

                List<GrantedAuthority> authorities = getGrantedAuthorities(userDetails);

                UsernamePasswordAuthenticationToken authentication =
                        new UsernamePasswordAuthenticationToken(
                                userDetails, null, authorities);

                authentication.setDetails(
                        new WebAuthenticationDetailsSource().buildDetails(request));

                SecurityContextHolder.getContext().setAuthentication(authentication);
            }
        } catch (Exception e) {
            log.error("could not authenticate");
        }
        chain.doFilter(request, response);
    }

    private static List<GrantedAuthority> getGrantedAuthorities(UserFromToken userDetails) {
        // Convert roles to Spring Security GrantedAuthorities with ROLE_ prefix
        List<GrantedAuthority> authorities = userDetails.roles().stream()
                .map(role -> new SimpleGrantedAuthority(role.toUpperCase()))
                .collect(Collectors.toCollection(ArrayList::new));
        authorities.add(new SimpleGrantedAuthority(Roles.GUEST)); // Add GUEST role to all JWT authenticated users
        return Collections.unmodifiableList(authorities);
    }

}
