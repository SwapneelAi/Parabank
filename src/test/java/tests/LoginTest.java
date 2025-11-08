package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.LoginPage;
import pages.BasePage;

public class LoginTest extends BaseTest {

    @Test
    public void testLoginAndLogout() {
        LoginPage loginPage = new LoginPage();

        // Use the registered username from RegistrationTest
        String username = BasePage.getRegisteredUsername();
        String password = "Password123"; // Same as registration

        // Login
        loginPage.login(username, password);

        // Verify dashboard loaded
        Assert.assertTrue(loginPage.isDashboardLoaded(), "Login failed or dashboard not loaded!");

        // Logout
        loginPage.logout();

        // Verify redirected to login page
        Assert.assertTrue(loginPage.isLoginPageDisplayed(), "Logout failed or login page not displayed!");
    }
}