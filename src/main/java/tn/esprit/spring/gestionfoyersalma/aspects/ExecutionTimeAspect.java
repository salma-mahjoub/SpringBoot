package tn.esprit.spring.gestionfoyersalma.aspects;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

@Aspect
@Component
@Slf4j
public class ExecutionTimeAspect {

    @Around("execution(* tn.esprit.spring.gestionfoyersalma.Services.ServicesImpl.ReservationServiceImp.ajouterReservation(..))")
    public Object measureExecutionTime(ProceedingJoinPoint joinPoint) throws Throwable {

        long start = System.currentTimeMillis();

        Object result = joinPoint.proceed(); // exécute la méthode

        long end = System.currentTimeMillis();

        log.info("Temps d'exécution de {} : {} ms",
                joinPoint.getSignature().getName(),
                (end - start)
        );

        return result;
    }
}
