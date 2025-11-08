package pages;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.WebDriver;
import drivers.DriverManager;

public class BasePage {

    protected WebDriver driver;
    protected WebDriverWait wait;
    public static String registeredUsername;

    public BasePage() {
        this.driver = DriverManager.getDriver();
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public static void setRegisteredUsername(String username) {
        registeredUsername = username;
        System.out.println("Saved Registered Username: " + registeredUsername);
    }

    public static String getRegisteredUsername() {
        return registeredUsername;
    }

    public WebElement waitForVisibility(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    public WebElement waitForClickable(By locator) {
        return wait.until(ExpectedConditions.elementToBeClickable(locator));
    }

    public void click(By locator) {
        waitForClickable(locator).click();
    }

    public void typeText(By locator, String text) {
        WebElement element = waitForClickable(locator);
        element.clear();
        element.sendKeys(text);
    }

    public boolean isDisplayed(By locator) {
        try {
            return waitForVisibility(locator).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public void selectDropdown(By locator, String visibleText) {
        Select select = new Select(waitForVisibility(locator));
        select.selectByVisibleText(visibleText);
    }

    public void uploadFile(By locator, String filePath) {
        waitForVisibility(locator).sendKeys(filePath);
    }

    public boolean verifyAction(String actionName, By locator) {
        try {
            boolean status = waitForVisibility(locator).isDisplayed();
            System.out.println(status ? actionName + " Successful!" : actionName + " Failed!");
            return status;
        } catch (Exception e) {
            System.out.println(actionName + " Failed! Exception: " + e.getMessage());
            return false;
        }
    }

    public void clickJS(By locator) {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].click();", driver.findElement(locator));
    }
}
