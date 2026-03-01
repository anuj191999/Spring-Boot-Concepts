package com.springboot.aspect;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.*;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class LoggingAspect {

    // Advice to be executed before the methods in the specified package
    // @Before: Indicates that this advice will be executed before the specified join points
    // "execution(* com.springboot.controllers.*.*(..))": Pointcut expression
    //  - execution: Specifies join points based on method execution
    //  - (* com.springboot.controllers.*.*(..)): Method signature pattern
    //      - *: Any return type
    //      - com.springboot.controllers: Package name
    //      - *.*: Any class and any method within the specified package
    //      - (..): Any number of arguments of any type
    @Before("execution(* com.springboot.controllers.*.*(..))")
    public void logBeforeControllerMethods() {
        System.out.println("Before Advice");
    }

    // Advice to be executed after the methods in the specified package return successfully
    // @AfterReturning: Indicates that this advice will be executed after the method returns successfully
    // pointcut: Pointcut expression specifying the join points
    // returning: The name of the parameter in the advice method that will hold the returned value
    @AfterReturning(pointcut = "execution(* com.springboot.controllers.*.*(..))", returning = "result")
    public void logAfterControllerMethods(Object result) {
        System.out.println("AfterReturning Advice " + result);
    }

    // Advice to be executed if the methods in the specified package throw an exception
    // @AfterThrowing: Indicates that this advice will be executed if the method throws an exception
    // pointcut: Pointcut expression specifying the join points
    // throwing: The name of the parameter in the advice method that will hold the thrown exception
    @AfterThrowing(pointcut = "execution(* com.springboot.controllers.*.*(..))", throwing = "exception")
    public void logAfterThrowingControllerMethods(Exception exception) {
        System.out.println("Exception thrown from controller method: " + exception.getMessage());
    }

    // Advice to be executed around the methods in the specified package
    // @Around: Indicates that this advice will be executed around the specified join points
    // The advice method can control when and if the target method is called
    @Around("execution(* com.springboot.controllers.*.*(..))")
    public Object logAroundControllerMethods(ProceedingJoinPoint joinPoint) throws Throwable {
        long start = System.currentTimeMillis();
        System.out.println("Method execution start time: " + start);

        // Proceed with the method execution
        Object proceed = joinPoint.proceed();

        long executionTime = System.currentTimeMillis() - start;
        System.out.println(joinPoint.getSignature() + " executed in " + executionTime + "ms");

        return proceed;
    }
}
