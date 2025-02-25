package sc.se.softcodesign.authentication;

import org.springframework.stereotype.Component;

@Component("roleConstants")
public class Roles {
    public static final String GUEST = "ROLE_GUEST";
    public static final String EMPLOYEE = "ROLE_EMPLOYEE";
    public static final String ADMIN = "ROLE_ADMIN";
}
