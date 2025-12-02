package tn.esprit.spring.gestionfoyersalma.config;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.*;
import org.springframework.stereotype.Component;

@Component
@Aspect
@Slf4j
public class LoggingAspect {


    @Before("execution(* tn.esprit.spring.gestionfoyersalma.Services.ServicesImpl.FoyerServiceImp*.*(..))")
    public void logMethodEntry(JoinPoint joinPoint) {
        String name = joinPoint.getSignature().getName();
        log.info("In method " + name + " : ");
    }
    @After("execution(* tn.esprit.spring.gestionfoyersalma.Services.ServicesImpl.FoyerServiceImp.*(..))")
    public void logMethodExit() {
        log.info("Exiting method ");
    }
    @AfterReturning("execution(* tn.esprit.spring.gestionfoyersalma.Services.ServicesImpl.FoyerServiceImp.*(..))")
    public void logMethodExistWithoutError() {
        log.info("Out of method without error ");
    }
    @AfterThrowing("execution(* tn.esprit.spring.gestionfoyersalma.Services.ServicesImpl.FoyerServiceImp.*(..))")
    public void logMethodWithError() {
        log.info("Out Of Method With Error ");
    }


}


