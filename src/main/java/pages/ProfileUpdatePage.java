package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;

public class ProfileUpdatePage extends BasePage {

    private By updateContactInfoLink = By.xpath("//a[text()='Update Contact Info']");
    public By addressField = By.id("customer.address.street");
    private By cityField = By.id("customer.address.city");
    private By stateField = By.id("customer.address.state");
    private By zipCodeField = By.id("customer.address.zipCode");
    public By phoneField = By.id("customer.phoneNumber");
    private By updateProfileButton = By.cssSelector("input[value='Update Profile']");
    private By successMessage = By.xpath("//div[@id='rightPanel']//p[contains(text(),'Profile Updated')]");

    // Navigate to Update Contact Info page
    public void goToUpdateProfilePage() {
        click(updateContactInfoLink);
    }

    // Update profile details and save
    public void updateProfile(String newAddress, String newCity, String newState,
                              String newZip, String newPhone) {
        typeText(addressField, newAddress);
        typeText(cityField, newCity);
        typeText(stateField, newState);
        typeText(zipCodeField, newZip);
        typeText(phoneField, newPhone);

        // Scroll to Update Profile button and click via JS
        WebElement btn = waitForVisibility(updateProfileButton);
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", btn);
        clickJS(updateProfileButton);
    }

    // Verify profile update success
    public boolean isUpdateSuccessful() {
        return isDisplayed(successMessage);
    }
}
