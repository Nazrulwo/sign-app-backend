package sc.se.softcodesign.exceptions;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Data
@AllArgsConstructor
public class ApiError{

    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd'T'HH:mm:ss")
    private LocalDateTime timestamp;
    private String message;
    private Integer errorCode;
    private List<FieldErrorDetails> fieldErrors;

    ApiError(LocalDateTime timestamp, String message, Integer errorCode) {
        this(timestamp, message, errorCode, null);
    }

    ApiError(String message, Integer errorCode) {
        this(LocalDateTime.now(), message, errorCode);
    }

    ApiError(String message) {
        this(message, null);
    }

    public void add(String objectName, String field, String message, String details, Object rejectedValue) {
        if (fieldErrors == null) {
            fieldErrors = new ArrayList<>();
        }
        fieldErrors.add(new FieldErrorDetails(objectName, field, message, details, rejectedValue));
    }
}
