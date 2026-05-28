package com.maincraft.contactform;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 * Contact Controller
 * Handles HTTP requests for the contact form
 * 
 * @RestController: Combines @Controller and @ResponseBody
 * - Indicates that the return value of methods should be written directly to HTTP response body
 * 
 * @CrossOrigin: Enables Cross-Origin Resource Sharing (CORS)
 * - Allows frontend to communicate with backend from different origins
 * - Prevents CORS errors when making requests from the browser
 */
@RestController
@CrossOrigin(origins = "*")
public class ContactController {

    /**
     * POST endpoint to handle contact form submissions
     * 
     * @PostMapping: Maps HTTP POST requests to this method
     * @RequestParam: Binds HTTP request parameters to method parameters
     * 
     * @param name    The name from the contact form
     * @param email   The email from the contact form
     * @param message The message from the contact form
     * @return        Success message to be sent back to frontend
     */
    @PostMapping("/contact")
    public String submitContactForm(
            @RequestParam("name") String name,
            @RequestParam("email") String email,
            @RequestParam("message") String message) {
        
        // Print the submitted form data to terminal console
        System.out.println("========================================");
        System.out.println("NEW CONTACT FORM SUBMISSION");
        System.out.println("========================================");
        System.out.println("Name: " + name);
        System.out.println("Email: " + email);
        System.out.println("Message: " + message);
        System.out.println("========================================");
        
        // Return success message to frontend
        return "Thank you " + name + "! Your message has been received successfully.";
    }
}
