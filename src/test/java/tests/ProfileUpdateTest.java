package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.LoginPage;
import pages.ProfileUpdatePage;
import pages.BasePage;

public class ProfileUpdateTest extends BaseTest {

    @Test
    public void testProfileUpdate() {
        LoginPage loginPage = new LoginPage();
        ProfileUpdatePage profilePage = new ProfileUpdatePage();

        // Login using previously registered user
        String username = BasePage.getRegisteredUsername();
        String password = "Password123"; // Same as registration
        loginPage.login(username, password);

        // Verify dashboard loaded
        Assert.assertTrue(loginPage.isDashboardLoaded(), "Login failed or dashboard not loaded!");

        // Navigate to Update Profile page
        profilePage.goToUpdateProfilePage();

        // Update profile details
        String newAddress = "742 Evergreen Terrace";
        String newCity = "Springfield";
        String newState = "IL";
        String newZip = "62704";
        String newPhone = "5551234567";

        profilePage.updateProfile(newAddress, newCity, newState, newZip, newPhone);

        // Verify update success
        Assert.assertTrue(profilePage.isUpdateSuccessful(), "Profile update failed!");

        // Optional: Logout and login again to verify data persisted
        loginPage.logout();
        loginPage.login(username, password);

        profilePage.goToUpdateProfilePage();
        // Here you can verify the fields contain updated values
        Assert.assertEquals(profilePage.waitForVisibility(profilePage.addressField).getAttribute("value"), newAddress);
        Assert.assertEquals(profilePage.waitForVisibility(profilePage.phoneField).getAttribute("value"), newPhone);
    }
}
