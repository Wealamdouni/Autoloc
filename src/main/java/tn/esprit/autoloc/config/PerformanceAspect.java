
package tn.esprit.autoloc.config;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class PerformanceAspect {

    private static final Logger log =
            LoggerFactory.getLogger(PerformanceAspect.class);

    @Around("execution(* tn.esprit.autoloc.Service..*.*(..))")
    public Object measurePerformance(ProceedingJoinPoint joinPoint)
            throws Throwable {

        long startTime = System.nanoTime();

        try {
            return joinPoint.proceed();
        } finally {

            long endTime = System.nanoTime();

            long executionTime =
                    (endTime - startTime) / 1_000_000;

            String methodName =
                    joinPoint.getSignature().getName();

            log.info("Méthode : {}", methodName);
            log.info("Temps d'exécution : {} ms", executionTime);

            if (executionTime > 1000) {
                log.warn(
                        "ATTENTION : La méthode {} a dépassé 1000 ms !",
                        methodName
                );
            }
        }
    }
}
