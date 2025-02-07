package sc.se.softcodesign.exceptions;


import org.springframework.security.core.AuthenticationException;

public class MissingBearerTokenException extends AuthenticationException {
    public MissingBearerTokenException(String message) {
        super(message);
    }
}
