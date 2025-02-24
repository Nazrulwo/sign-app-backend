package sc.se.softcodesign.db.annotations;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Target({ElementType.METHOD, ElementType.TYPE}) // This annotation is applicable to classes
@Retention(RetentionPolicy.RUNTIME) // Retained at runtime
public @interface EnableDeletedFilter {
    Class<?> value();
    String name() default "deletedFilter";
}
