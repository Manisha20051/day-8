package com.example.demo.service;

import org.springframework.stereotype.Service;

/**
 * InterviewService holds the core "business logic" of our demo.
 *
 * @Service marks this class as a Spring-managed bean belonging to the
 * service layer. Spring's component scanning picks it up and registers it
 * in the application context, making it injectable elsewhere (e.g. into
 * the controller). It is also this bean's methods that Spring AOP will
 * proxy in order to weave in the aspect's advice.
 */
@Service
public class InterviewService {

    /**
     * The target business method that our AOP aspect will intercept.
     * When called, Spring wraps this method inside a dynamic proxy so that
     * the advice defined in InterviewAspect runs before/after/around it.
     */
    public void attendInterview() {
        System.out.println("Preparing for Interview...");
        System.out.println("Attending Interview...");
        System.out.println("Interview Completed.");
    }
}
