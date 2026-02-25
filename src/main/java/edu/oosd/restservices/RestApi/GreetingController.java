package edu.oosd.restservices.RestApi;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.concurrent.atomic.AtomicLong;

class HomeInfo {
    private String message;
    private String status;
    private String home;
    private String greeting;

    public HomeInfo() {
        this.message = "Welcome to RestApi";
        this.status = "SUCCESS";
        this.home = "http://localhost:8080/";
        this.greeting = "http://localhost:8080/greeting?name=YourName";
    }

    // getters
    public String getMessage() { return message; }
    public String getStatus() { return status; }
    public String getHome() { return home; }
    public String getGreeting() { return greeting; }
}

@RestController
public class GreetingController {
    private static final String template = "Hello, %s!";
    private static final String template_home = "Hello! You are at %s";
    private final AtomicLong counter = new AtomicLong();

    // / endpoint
    @GetMapping("/")
    public HomeInfo home() {
        return new HomeInfo();
    }

    @GetMapping("/greeting")
    public Greeting greeting(@RequestParam(defaultValue = "World") String name) {
        return new Greeting(counter.incrementAndGet(), String.format(template, name));
    }

}
