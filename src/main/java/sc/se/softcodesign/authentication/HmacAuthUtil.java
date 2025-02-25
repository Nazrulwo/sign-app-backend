package sc.se.softcodesign.authentication;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;

import org.apache.commons.lang3.StringUtils;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;

import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.Base64;
import java.util.Collections;

@Slf4j
public class HmacAuthUtil {

    public static final String APP_TOKEN = "X-App-Token";
    public static final String ANONYMOUS = "anonymous";
    private final String sharedSecret;
    private final int tokenExpirySeconds;

    // TODO: this is a temporary solution, use proper azure ad authentication
    public HmacAuthUtil(String sharedSecret,
                        int tokenExpirySeconds) {
        if(StringUtils.isBlank(sharedSecret)) {
            throw new IllegalArgumentException("Shared secret must not be blank");
        }
        this.sharedSecret = sharedSecret;
        this.tokenExpirySeconds = tokenExpirySeconds;
    }

    void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain chain)
            throws ServletException, IOException {

        String token = request.getHeader(APP_TOKEN);

        if (token == null) {
            chain.doFilter(request, response);
            return;
        }

        if (!isValidToken(token)) {
            log.error("HMAC token is invalid");
            throw new BadCredentialsException("Invalid token");
        }

        setAuthentication(request);
        chain.doFilter(request, response);
    }

    protected void setAuthentication(HttpServletRequest request) {
        // Note the ROLE_ prefix required by Spring Security
        GrantedAuthority authority = new SimpleGrantedAuthority(Roles.GUEST);

        UsernamePasswordAuthenticationToken authentication =
                new UsernamePasswordAuthenticationToken(
                        ANONYMOUS, null, Collections.singletonList(authority));

        authentication.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
        SecurityContextHolder.getContext().setAuthentication(authentication);
    }

    private boolean isValidToken(String token) {
        try {
            // Split token into timestamp and signature
            String[] parts = token.split("\\.");
            if (parts.length != 2) return false;

            String timestampStr = parts[0];
            String receivedSignature = parts[1];

            long timestamp = Long.parseLong(timestampStr);
            long currentTimestamp = System.currentTimeMillis() / 1000;

            // Check if token has expired
            if (currentTimestamp - timestamp > tokenExpirySeconds) {
                return false;
            }

            // Generate expected HMAC signature
            String expectedSignature = generateHmacSHA256(timestampStr, sharedSecret);

            // Compare signatures (timing-safe comparison recommended)
            return expectedSignature.equals(receivedSignature);
        } catch (Exception e) {
            return false;
        }
    }

    private static String generateHmacSHA256(String message, String secret) throws Exception {
        Mac mac = Mac.getInstance("HmacSHA256");
        SecretKeySpec secretKeySpec = new SecretKeySpec(secret.getBytes(StandardCharsets.UTF_8), "HmacSHA256");
        mac.init(secretKeySpec);
        byte[] hmacBytes = mac.doFinal(message.getBytes(StandardCharsets.UTF_8));
        return Base64.getEncoder().encodeToString(hmacBytes);
    }


}
