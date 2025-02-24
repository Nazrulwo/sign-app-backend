package sc.se.softcodesign.db;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.reflect.MethodSignature;
import org.hibernate.Session;
import org.hibernate.annotations.Filter;
import org.springframework.core.annotation.AnnotationUtils;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;
import sc.se.softcodesign.db.annotations.EnableDeletedFilter;

import java.lang.reflect.Method;

@Aspect
@Component
public class DeletedFilterAspect {

    @PersistenceContext
    private EntityManager entityManager;

    @Around("within(@sc.se.softcodesign.db.annotations.EnableDeletedFilter *) || execution(@sc.se.softcodesign.db.annotations.EnableDeletedFilter * *(..))")
    public Object applyDeletedFilter(ProceedingJoinPoint joinPoint) throws Throwable {
        // Get method signature
        MethodSignature signature = (MethodSignature) joinPoint.getSignature();
        Method method = signature.getMethod();

        // Try to get @EnableDeletedFilter from method or class
        EnableDeletedFilter annotation = AnnotationUtils.findAnnotation(method, EnableDeletedFilter.class);
        if (annotation == null) {
            annotation = AnnotationUtils.findAnnotation(joinPoint.getTarget().getClass(), EnableDeletedFilter.class);
        }

        if (annotation == null) {
            return joinPoint.proceed(); // Skip if annotation is absent
        }

        // Get entity class from annotation
        Class<?> entityClass = annotation.value();
        if (entityClass == null) {
            return joinPoint.proceed(); // Skip if no entity is provided
        }

        // Check if entity has @Filter(name = "deletedFilter")
        Filter filterAnnotation = AnnotationUtils.findAnnotation(entityClass, Filter.class);
        if (filterAnnotation == null || !annotation.name().equals(filterAnnotation.name())) {
            return joinPoint.proceed(); // Skip if the entity does not have the correct filter
        }

        Session session = entityManager.unwrap(Session.class);
        session.enableFilter(annotation.name());

        try {
            return joinPoint.proceed();
        } finally {
            session.disableFilter(annotation.name());
        }
    }
}