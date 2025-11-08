package pages;

import org.openqa.selenium.By;

public class LoginPage extends BasePage {

    private By usernameField = By.name("username");
    private By passwordField = By.name("password");
    private By loginButton = By.cssSelector("input[value='Log In']");
    private By dashboardTitle = By.xpath("//h1[contains(text(),'Accounts Overview')]"); // Adjust as needed
    private By logoutLink = By.xpath("//a[contains(text(),'Log Out')]"); // Logout link on dashboard

    // Fill login form and submit
    public void login(String username, String password) {
        typeText(usernameField, username);
        typeText(passwordField, password);
        click(loginButton);
    }

    // Verify dashboard is loaded
    public boolean isDashboardLoaded() {
        return isDisplayed(dashboardTitle);
    }

    // Perform logout
    public void logout() {
        click(logoutLink);
    }

    // Verify login page after logout
    public boolean isLoginPageDisplayed() {
        return isDisplayed(usernameField);
    }
}
