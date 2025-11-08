package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import pages.RegistrationPage;

public class RegistrationTest extends BaseTest{
	
	@Test
	public void testUserRegistration() {
		
		// Navigate to Registration page
		RegistrationPage registrationPage = new RegistrationPage();
		registrationPage.goToRegistrationPage();
		
		// Generate a unique username to avoid duplicates
		String uniqueUsername = "batman" + System.currentTimeMillis();
		
		// Fill the registration form
		registrationPage.fillRegistrationForm(
	                "John",          // First Name
	                "Doe",           // Last Name
	                "123 Main St",   // Address
	                "New York",      // City
	                "NY",            // State
	                "10001",         // Zip Code
	                "1234567890",    // Phone
	                "123-45-6789",   // SSN
	                uniqueUsername,  // Username
	                "Password123"    // Password
	        );		
		

		  // Submit the registration form
		registrationPage.submitRegistration();
		
        // Save registered username for other tests
        pages.BasePage.setRegisteredUsername(uniqueUsername);
        
        // Verify registration was successful
        Assert.assertTrue(registrationPage.isRegistrationSuccessful(), "Registration failed!");
	}
}
