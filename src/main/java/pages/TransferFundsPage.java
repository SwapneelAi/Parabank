package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;

public class TransferFundsPage extends BasePage {

    private By transferFundsLink = By.xpath("//a[text()='Transfer Funds']");
    private By amountField = By.id("amount");
    private By fromAccountDropdown = By.id("fromAccountId");
    private By toAccountDropdown = By.id("toAccountId");
    private By transferButton = By.cssSelector("input[value='Transfer']");
    private By successMessage = By.xpath("//div[@id='rightPanel']//p[contains(text(),'was successfully transferred')]");

    // Navigate to Transfer Funds page
    public void goToTransferFundsPage() {
        click(transferFundsLink);
    }

    // Fill transfer form
    public void transferFunds(String amount, String fromAccount, String toAccount) {
        typeText(amountField, amount);
        selectDropdown(fromAccountDropdown, fromAccount);
        selectDropdown(toAccountDropdown, toAccount);

        // Scroll to Transfer button and click via JS
        WebElement btn = waitForVisibility(transferButton);
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", btn);
        clickJS(transferButton); // Use JS click instead of normal click
    }

    // Verify transfer success
    public boolean isTransferSuccessful() {
        return isDisplayed(successMessage);
    }
}
