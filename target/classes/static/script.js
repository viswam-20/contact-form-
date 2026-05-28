// ========================================
// Contact Form JavaScript
// Handles form submission and communication with Spring Boot backend
// ========================================

// Get the contact form element
const contactForm = document.getElementById('contactForm');

// Get the success message element
const successMessage = document.getElementById('successMessage');

/**
 * Event listener for form submission
 * Prevents default form submission and handles it with JavaScript
 */
contactForm.addEventListener('submit', function(event) {
    // Prevent the default form submission behavior
    // This stops the page from reloading when the form is submitted
    event.preventDefault();
    
    // Get form data
    const name = document.getElementById('name').value;
    const email = document.getElementById('email').value;
    const message = document.getElementById('message').value;
    
    // Create URL-encoded form data
    // Spring Boot @RequestParam expects form data in this format
    const formData = new URLSearchParams();
    formData.append('name', name);
    formData.append('email', email);
    formData.append('message', message);
    
    // Send POST request to Spring Boot backend
    // Using the Fetch API to make asynchronous HTTP requests
    fetch('/contact', {
        method: 'POST',
        headers: {
            'Content-Type': 'application/x-www-form-urlencoded',
        },
        body: formData
    })
    .then(response => {
        // Check if the response is successful
        if (response.ok) {
            // Parse the response as text
            return response.text();
        } else {
            // Throw an error if the response is not successful
            throw new Error('Network response was not ok');
        }
    })
    .then(data => {
        // Log the success message to console
        console.log('Success:', data);
        
        // Show the success message to the user
        successMessage.classList.remove('hidden');
        successMessage.querySelector('p').textContent = '✓ ' + data;
        
        // Reset the form after successful submission
        contactForm.reset();
        
        // Hide the success message after 5 seconds
        setTimeout(() => {
            successMessage.classList.add('hidden');
        }, 5000);
    })
    .catch(error => {
        // Log any errors to the console
        console.error('Error:', error);
        
        // Show error message to the user
        successMessage.classList.remove('hidden');
        successMessage.querySelector('p').textContent = '✗ Error sending message. Please try again.';
        successMessage.style.background = '#f44336';
        
        // Hide the error message after 5 seconds
        setTimeout(() => {
            successMessage.classList.add('hidden');
            successMessage.style.background = '#4caf50';
        }, 5000);
    });
});
