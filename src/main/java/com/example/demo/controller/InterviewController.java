package com.example.demo.controller;

import com.example.demo.service.InterviewService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * InterviewController exposes an HTTP endpoint used to trigger the
 * business method (and, transitively, all AOP advice).
 *
 * @RestController - A convenience annotation combining @Controller and
 *                    @ResponseBody. It marks this class as a Spring MVC
 *                    controller whose methods' return values are written
 *                    directly to the HTTP response body (e.g. as plain
 *                    text/JSON) rather than being resolved to a view name.
 */
@RestController
public class InterviewController {

    // The service is injected via constructor injection (Spring automatically
    // wires the InterviewService bean here since it is the only public constructor).
    private final InterviewService interviewService;

    public InterviewController(InterviewService interviewService) {
        this.interviewService = interviewService;
    }

    /**
     * @GetMapping("/interview") maps HTTP GET requests for "/interview" to
     * this method. Calling this endpoint invokes attendInterview() on the
     * Spring-managed (AOP-proxied) InterviewService bean, which in turn
     * triggers all advice defined in InterviewAspect.
     */
    @GetMapping("/interview")
    public String interview() {
        interviewService.attendInterview();
        return "Interview process triggered! Check the console for AOP advice output.";
    }
}
