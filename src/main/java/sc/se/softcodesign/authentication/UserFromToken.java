package sc.se.softcodesign.authentication;

import java.util.List;

public record UserFromToken(
    String oid,
    String name,
    String unique_name, List<String> roles) {
}
