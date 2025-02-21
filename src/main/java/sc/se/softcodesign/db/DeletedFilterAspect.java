package sc.se.softcodesign.db;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.hibernate.Session;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class DeletedFilterAspect {

    @PersistenceContext
    private EntityManager entityManager;

    @Around("within(@sc.se.softcodesign.db.annotations.EnableDeletedFilter *)")
    public Object applyDeletedFilter(ProceedingJoinPoint joinPoint) throws Throwable {
        Session session = entityManager.unwrap(Session.class);
        session.enableFilter("deletedFilter"); // Enable filter before execution

        try {
            return joinPoint.proceed(); // Proceed with the method execution
        } finally {
            session.disableFilter("deletedFilter"); // Disable filter after execution
        }
    }
}