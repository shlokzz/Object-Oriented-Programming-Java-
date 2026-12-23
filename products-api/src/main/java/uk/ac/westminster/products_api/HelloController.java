package uk.ac.westminster.products_api;

import io.swagger.v3.oas.annotations.Operation;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDate;

/**
 * Week 1 starter controller.
 * Already provided:
 *   GET /hello   -> a simple greeting
 *   GET /status  -> a simple status message
 * TODO (Lab Activity 3):
 *   Add a new endpoint GET /goodbye that returns the String
 *   "Goodbye from Spring Boot!"
 */

@RestController
public class HelloController {

    @Operation(summary = "Display hello message",
            description = "Returns a welcome message from the Spring Boot application.")
    @GetMapping("/hello")
    public String hello(){
        return "Hello from Spring Boots!";
    }

    @Operation( summary = "Check API status",
            description = "Returns a message indicating that the API is running, along with the current date.")
    @GetMapping("/status")
    public String status(){
        return "API running -" + LocalDate.now().toString();
    }

    @Operation(summary = "Get application information",
            description = "Returns a simple information message from the InfoController.")
    @GetMapping("/InfoController")
    public String InfoController(){
        return  "Info";
    }

    // TODO (Activity 3): add your /goodbye endpoint here.
    @Operation(summary = "Display goodbye message",
            description = "Returns a goodbye message from the Spring Boot application.")
    @GetMapping("/goodbye")
    public String  goodbye() {
        return "Goodbye! from SpringBoot";
    }

}
