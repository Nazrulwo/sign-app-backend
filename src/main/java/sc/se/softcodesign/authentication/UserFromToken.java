package sc.se.softcodesign.authentication;



public record UserFromToken(
    String oid,
    String name,
    String unique_name) {
}
