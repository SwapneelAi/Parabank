package pages;

import org.openqa.selenium.By;

public class RegistrationPage extends BasePage {

    // Locators
    private By registerLink = By.xpath("//a[contains(text(),'Register')]");
    private By firstNameField = By.id("customer.firstName");
    private By lastNameField = By.id("customer.lastName");
    private By addressField = By.id("customer.address.street");
    private By cityField = By.id("customer.address.city");
    private By stateField = By.id("customer.address.state");
    private By zipCodeField = By.id("customer.address.zipCode");
    private By phoneField = By.id("customer.phoneNumber");
    private By ssnField = By.id("customer.ssn");
    private By usernameField = By.id("customer.username");
    private By passwordField = By.id("customer.password");
    private By confirmPasswordField = By.id("repeatedPassword");
    private By registerButton = By.cssSelector("input[value='Register']");
    private By loginPageTitle = By.xpath("//h1[contains(text(),'Welcome')]");

    // Navigate to registration page
    public void goToRegistrationPage() {
        click(registerLink);
    }

    // Fill the registration form
    public void fillRegistrationForm(String fname, String lname, String address, String city,
                                     String state, String zip, String phone, String ssn,
                                     String uname, String pass) {
        typeText(firstNameField, fname);
        typeText(lastNameField, lname);
        typeText(addressField, address);
        typeText(cityField, city);
        typeText(stateField, state);
        typeText(zipCodeField, zip);
        typeText(phoneField, phone);
        typeText(ssnField, ssn);
        typeText(usernameField, uname);
        typeText(passwordField, pass);
        typeText(confirmPasswordField, pass);
    }

    // Submit registration and optionally return LoginPage
    public void submitRegistration() {
        click(registerButton);
    }

    // Optionally, verify registration success by checking login page
    public boolean isRegistrationSuccessful() {
        return isDisplayed(loginPageTitle);
    }
}
