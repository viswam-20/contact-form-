# Maincraft Internship Task 1 - Contact Form Project

A full-stack Java Spring Boot application with a modern, responsive landing page and contact form.

## Project Structure

```
contactform/
│
├── src/main/java/com/maincraft/contactform/
│   ├── ContactformApplication.java    # Main Spring Boot application class
│   └── ContactController.java         # REST Controller for handling form submissions
│
├── src/main/resources/static/
│   ├── index.html                     # Modern landing page with contact form
│   ├── style.css                      # Responsive CSS with gradients and animations
│   └── script.js                      # JavaScript for form handling
│
├── pom.xml                            # Maven configuration file
└── README.md                          # This file
```

## Tech Stack

- **Backend**: Java Spring Boot 3.2.0
- **Build Tool**: Maven
- **Frontend**: HTML5, CSS3, JavaScript (ES6+)
- **Java Version**: 17

## Prerequisites

Before running this project, ensure you have:

1. **Java Development Kit (JDK) 17** or higher installed
   - Download from: https://www.oracle.com/java/technologies/downloads/
   - Verify installation: `java -version`

2. **Apache Maven** installed
   - Download from: https://maven.apache.org/download.cgi
   - Verify installation: `mvn -version`

3. **VS Code** (recommended) or any IDE
   - Install the "Extension Pack for Java" extension for VS Code

## How to Run the Project

### Method 1: Using Maven Command (Terminal)

1. **Navigate to the project directory**:
   ```bash
   cd /Users/viswam/Desktop/task/contactform
   ```

2. **Run the project using Maven**:
   ```bash
   mvn spring-boot:run
   ```

3. **Wait for the application to start**:
   - You'll see "Started ContactformApplication" in the terminal
   - The application runs on port 8080 by default

### Method 2: Using VS Code

1. **Open the project in VS Code**:
   ```bash
   code /Users/viswam/Desktop/task/contactform
   ```

2. **Install the Extension Pack for Java** (if not already installed)

3. **Open ContactformApplication.java**

4. **Click the "Run" button** above the main method or press `F5`

## Access the Application

Once the application is running:

- **URL to open in browser**: http://localhost:8080
- **Landing page**: http://localhost:8080/index.html (or just http://localhost:8080)

## Testing the Contact Form

1. Open http://localhost:8080 in your browser
2. Scroll to the Contact section
3. Fill in the form:
   - Name: Enter your name
   - Email: Enter your email address
   - Message: Enter your message
4. Click "Send Message"
5. You'll see a success message on the page
6. Check the terminal for the submitted data

## Expected Output in Terminal

When you submit the contact form, you'll see the following output in your terminal:

```
========================================
NEW CONTACT FORM SUBMISSION
========================================
Name: [Your Name]
Email: [Your Email]
Message: [Your Message]
========================================
```

## Features Implemented

### Backend (Spring Boot)
- ✅ `@RestController` for REST API endpoints
- ✅ `@PostMapping("/contact")` to handle form submissions
- ✅ `@RequestParam` to extract form data
- ✅ `@CrossOrigin` to prevent CORS issues
- ✅ Console logging of submitted form data
- ✅ Success message returned to frontend

### Frontend (HTML/CSS/JavaScript)
- ✅ Modern, responsive landing page
- ✅ Hero section with gradient background
- ✅ Navigation bar with smooth scrolling
- ✅ About section with feature cards
- ✅ Contact form with validation
- ✅ Footer section
- ✅ Attractive gradients and hover effects
- ✅ Shadows and proper spacing
- ✅ Mobile-friendly responsive design
- ✅ JavaScript form handling with fetch API
- ✅ Success message display
- ✅ Form reset after submission

## Project Highlights

- **No CORS Issues**: Backend configured with `@CrossOrigin(origins = "*")`
- **Beginner Friendly**: Code includes detailed comments for understanding
- **Modern UI**: Gradient backgrounds, smooth animations, and hover effects
- **Responsive Design**: Works seamlessly on desktop, tablet, and mobile devices
- **Real-time Feedback**: Success/error messages displayed to users
- **Console Logging**: All form submissions printed to terminal for debugging

## Troubleshooting

### Port 8080 Already in Use

If you get an error that port 8080 is already in use:

1. **Stop the process using port 8080**:
   ```bash
   lsof -ti:8080 | xargs kill -9
   ```

2. **Or run on a different port**:
   ```bash
   mvn spring-boot:run -Dspring-boot.run.arguments=--server.port=8081
   ```

### Maven Build Failures

If Maven build fails:

1. **Clean and rebuild**:
   ```bash
   mvn clean install
   ```

2. **Skip tests** (if test failures occur):
   ```bash
   mvn spring-boot:run -DskipTests
   ```

### Java Version Issues

If you encounter Java version issues:

1. **Check your Java version**:
   ```bash
   java -version
   ```

2. **Ensure you're using Java 17 or higher**
   - Update JAVA_HOME environment variable if needed

## Additional Resources

- [Spring Boot Documentation](https://spring.io/projects/spring-boot)
- [Maven Documentation](https://maven.apache.org/guides/)
- [MDN Web Docs - Fetch API](https://developer.mozilla.org/en-US/docs/Web/API/Fetch_API)

## License

This project is created for Maincraft Internship Task 1.

---

**Happy Coding! 🚀**
