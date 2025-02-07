package sc.se.softcodesign.exceptions;


public record FieldErrorDetails(
        String objectName, String field,
        String message, String details,
        Object rejectedValue) {
}