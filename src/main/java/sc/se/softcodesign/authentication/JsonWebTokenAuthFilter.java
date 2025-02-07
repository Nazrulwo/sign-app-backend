package sc.se.softcodesign.authentication;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import lombok.extern.slf4j.Slf4j;

import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.net.MalformedURLException;
import java.util.Collections;

@Slf4j
public class JsonWebTokenAuthFilter extends OncePerRequestFilter {

    private JsonWebTokenUtil jsonWebTokenUtil;

    public JsonWebTokenAuthFilter(String audienceAd, String azureValidationUrl)
            throws MalformedURLException {

        this.jsonWebTokenUtil = new JsonWebTokenUtil(audienceAd, azureValidationUrl);
    }

    @Override
    protected void doFilterInternal(
            HttpServletRequest request, HttpServletResponse response, FilterChain chain)
            throws AuthenticationException, ServletException, IOException {

        String authHeader = request.getHeader("Authorization");

        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            chain.doFilter(request, response);
            return;
        }

        try {

            String token = jsonWebTokenUtil.getBearerToken(request);

            if (token != null && SecurityContextHolder.getContext().getAuthentication() == null) {
                UserFromToken userDetails = jsonWebTokenUtil.authenticate(token);

                GrantedAuthority authority = new SimpleGrantedAuthority("AD_USER");

                UsernamePasswordAuthenticationToken authentication =
                        new UsernamePasswordAuthenticationToken(
                                userDetails, null, Collections.singletonList(authority));

                authentication.setDetails(
                        new WebAuthenticationDetailsSource().buildDetails(request));

                SecurityContextHolder.getContext().setAuthentication(authentication);
            }
        } catch (Exception e) {
            log.debug("could not authenticate");
        }
        chain.doFilter(request, response);
    }
}
