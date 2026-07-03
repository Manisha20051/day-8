package com.example.demo.aspect;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.aspectj.lang.annotation.Pointcut;
import org.springframework.stereotype.Component;

/**
 * InterviewAspect defines cross-cutting logic that runs around the
 * InterviewService.attendInterview() business method, without modifying
 * that method itself. This is the core idea of Aspect-Oriented Programming:
 * separating cross-cutting concerns (logging, auditing, security, etc.)
 * from business logic.
 *
 * @Aspect     - Marks this class as an AspectJ aspect, i.e. a module containing
 *               advice (the code to run) and pointcuts (where to run it).
 *               Spring AOP reads this annotation to know it should weave this
 *               class's advice into matching join points.
 *
 * @Component  - Registers this aspect as a regular Spring bean so that the
 *               Spring container manages its lifecycle and Spring AOP's
 *               auto-proxy mechanism can detect it during component scanning.
 *               (Without @Component, Spring would never find this @Aspect.)
 */
@Aspect
@Component
public class InterviewAspect {

    /**
     * A reusable Pointcut expression describing WHERE the advice should apply.
     * This matches the execution of the attendInterview() method inside
     * InterviewService, regardless of its arguments ("(..)" means any args).
     *
     * Other advice methods reference this pointcut by name
     * (interviewPointcut()) instead of repeating the expression each time.
     */
    @Pointcut("execution(* com.example.demo.service.InterviewService.attendInterview(..))")
    public void interviewPointcut() {
        // Empty method body - this method is just a named handle for the pointcut expression above.
    }

    /**
     * @Before advice runs BEFORE the target method (attendInterview()) executes.
     * Typical use cases: logging, authentication checks, input validation.
     */
    @Before("interviewPointcut()")
    public void beforeInterview() {
        System.out.println("Wake up.");
        System.out.println("Get ready.");
        System.out.println("Prepare for interview.");
    }

    /**
     * @After advice runs AFTER the target method completes, regardless of
     * whether it returned normally or threw an exception (similar to a
     * "finally" block). Typical use cases: releasing resources, cleanup.
     */
    @After("interviewPointcut()")
    public void afterInterview() {
        System.out.println("Go home.");
        System.out.println("Sleep.");
    }

    /**
     * @AfterReturning advice runs ONLY when the target method completes
     * successfully (i.e. it returns normally without throwing an exception).
     * Typical use cases: post-processing successful results, success notifications.
     */
    @AfterReturning("interviewPointcut()")
    public void afterReturningInterview() {
        System.out.println("Congratulations! Interview completed successfully.");
    }

    /**
     * @AfterThrowing advice runs ONLY when the target method throws an exception.
     * Typical use cases: error logging, alerting, exception auditing.
     */
    @AfterThrowing("interviewPointcut()")
    public void afterThrowingInterview() {
        System.out.println("Interview failed because of an exception.");
    }

    /**
     * @Around advice is the most powerful advice type. It completely wraps
     * the target method execution, giving full control over whether/when the
     * method actually runs. It MUST call proceed() to invoke the target
     * method (and can also skip it, change arguments, or change the return
     * value). Typical use cases: performance timing, transaction management,
     * caching.
     *
     * @param joinPoint represents the intercepted method call; calling
     *                  proceed() on it invokes the next advice in the chain
     *                  or, ultimately, the target method itself.
     */
    @Around("interviewPointcut()")
    public Object aroundInterview(ProceedingJoinPoint joinPoint) throws Throwable {
        System.out.println("=== Around Before ===");
        Object result = joinPoint.proceed(); // Invokes the target method (attendInterview())
        System.out.println("=== Around After ===");
        return result;
    }
}
