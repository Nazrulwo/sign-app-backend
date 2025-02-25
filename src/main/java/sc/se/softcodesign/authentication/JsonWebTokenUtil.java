package sc.se.softcodesign.authentication;

import com.auth0.jwk.Jwk;
import com.auth0.jwk.JwkException;
import com.auth0.jwk.JwkProvider;
import com.auth0.jwk.JwkProviderBuilder;
import com.auth0.jwt.JWT;
import com.auth0.jwt.algorithms.Algorithm;
import com.auth0.jwt.interfaces.DecodedJWT;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.constraints.NotNull;

import lombok.extern.slf4j.Slf4j;

import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.CredentialsExpiredException;

import sc.se.softcodesign.exceptions.MissingBearerTokenException;

import java.net.MalformedURLException;
import java.net.URL;
import java.security.interfaces.RSAPublicKey;
import java.util.Date;
import java.util.List;
import java.util.concurrent.TimeUnit;

@Slf4j
public class JsonWebTokenUtil {

    private String audienceAd;
    private JwkProvider provider;

    public JsonWebTokenUtil(String audienceAd, String azureValidationUrl)
            throws MalformedURLException {
        this.audienceAd = audienceAd;
        this.provider =
                new JwkProviderBuilder(new URL(azureValidationUrl))
                        .cached(10, 24, TimeUnit.HOURS)
                        .timeouts(15000, 15000)
                        .build();
    }

    @NotNull
    public String getBearerToken(@NotNull HttpServletRequest request)
            throws MissingBearerTokenException {

        final String authorizationHeaderValue = request.getHeader("Authorization");

        if (authorizationHeaderValue == null) {
            throw new MissingBearerTokenException("No authorization set");
        }

        String BEARER = "Bearer ";

        return authorizationHeaderValue.substring(BEARER.length());
    }

    public UserFromToken authenticate(@NotNull String jwt) throws JwkException {
        DecodedJWT decodedJWT = decode(jwt);
        if (isAAD(jwt)) {
            return validateAAD(decodedJWT);
        } else {
            throw new BadCredentialsException("Audience mismatch");
        }
    }

    private boolean isAAD(String jwt) {
        String audienceFromToken = retrieveAudience(jwt);
        return audienceFromToken != null && audienceFromToken.equals(audienceAd);
    }

    private String retrieveAudience(String jwt) {
        try {
            DecodedJWT decodedJWT = decode(jwt);
            return getAudienceFromJwt(decodedJWT).get(0);
        } catch (NullPointerException e) {
            return "";
        } catch (Exception e) {
            log.error("Exception when fetching audience: " + e);
            return "";
        }
    }

    public List<String> getAudienceFromJwt(DecodedJWT jwt) {
        return jwt.getAudience();
    }

    public DecodedJWT decode(String jwtToken) {
        return JWT.decode(jwtToken);
    }

    public UserFromToken validateAAD(DecodedJWT decodedJWT) throws JwkException {
        boolean expirationDateIsOk = decodedJWT.getExpiresAt().after(new Date());
        if (!expirationDateIsOk) {
            throw new CredentialsExpiredException("AAD token is expired");
        }

        try {
            Jwk jwk = provider.get(decodedJWT.getKeyId());
            Algorithm algorithm = Algorithm.RSA256((RSAPublicKey) jwk.getPublicKey(), null);
            algorithm.verify(decodedJWT);

            return new UserFromToken(
                    decodedJWT.getClaim("oid").asString(),
                    decodedJWT.getClaim("name").asString(),
                    decodedJWT.getClaim("unique_name").asString(),
                    decodedJWT.getClaim("roles") != null?
                            decodedJWT.getClaim("roles").asList(String.class) : List.of());

        } catch (Exception e) {
            log.debug("AAD token validation exception:");
            log.error(e.getMessage());
            log.error(e.toString());
            throw e;
        }
    }
}
