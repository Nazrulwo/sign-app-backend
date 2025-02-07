package sc.se.softcodesign.exceptions;

import java.io.IOException;

public class MsGraphRequestFailedException extends IOException {
    public MsGraphRequestFailedException(String message) {
        super(message);
    }
}
