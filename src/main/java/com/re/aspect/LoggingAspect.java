package com.re.aspect;

import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class LoggingAspect {

    @AfterThrowing(pointcut = "execution(* com.re.service..*.*(..))", throwing = "ex")
    public void logAfterThrowing(Exception ex) {
        System.out.println("Ghi log bí mật: " + ex.getMessage());
    }
}
