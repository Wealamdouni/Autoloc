
package tn.esprit.autoloc.config;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import java.util.Arrays;

@Aspect
@Component
public class LoggingAspect {

    private static final Logger log =
            LoggerFactory.getLogger(LoggingAspect.class);

    @Before("execution(* tn.esprit.autoloc.Service..*.*(..))")
    public void logBefore(JoinPoint joinPoint) {

        String methodName = joinPoint.getSignature().getName();
        Object[] parameters = joinPoint.getArgs();

        log.info("Début de la méthode : {}", methodName);
        log.info("Paramètres : {}", Arrays.deepToString(parameters));
    }

    @After("execution(* tn.esprit.autoloc.Service..*.*(..))")
    public void logAfter(JoinPoint joinPoint) {

        String methodName = joinPoint.getSignature().getName();

        log.info("Fin de la méthode : {}", methodName);
    }
}
