package com.example.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Main entry point of the Spring Boot application.
 *
 * @SpringBootApplication is a convenience annotation that combines three annotations:
 *   1. @Configuration     - Marks this class as a source of bean definitions.
 *   2. @EnableAutoConfiguration - Tells Spring Boot to auto-configure the application
 *                                 context based on the dependencies on the classpath
 *                                 (e.g. it sees spring-boot-starter-aop and
 *                                 automatically enables AspectJ auto-proxying).
 *   3. @ComponentScan     - Tells Spring to scan the current package (com.example.demo)
 *                           and all sub-packages for components such as @Service,
 *                           @RestController, and @Aspect/@Component classes, and
 *                           register them as Spring beans.
 */
@SpringBootApplication
public class AopApplication {

    public static void main(String[] args) {
        // Bootstraps the Spring application context and starts the embedded web server.
        SpringApplication.run(AopApplication.class, args);
    }
}
