package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;

public class LoanRequestPage extends BasePage {

    private By requestLoanLink = By.xpath("//a[text()='Request Loan']");
    private By loanAmountField = By.id("amount");
    private By downPaymentField = By.id("downPayment");
    private By fromAccountDropdown = By.id("fromAccountId");
    private By applyNowButton = By.cssSelector("input[value='Apply Now']");
    private By confirmationMessage = By.xpath("//div[@id='rightPanel']//h1[contains(text(),'Loan Application Processed')]");

    // Navigate to Request Loan page
    public void goToRequestLoanPage() {
        click(requestLoanLink);
    }

    // Fill loan form and submit
    public void applyForLoan(String amount, String downPayment, String fromAccount) {
        typeText(loanAmountField, amount);
        typeText(downPaymentField, downPayment);
        selectDropdown(fromAccountDropdown, fromAccount);

        // Wait for Apply Now button and click via JS
        WebElement btn = waitForVisibility(applyNowButton); // explicit wait
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", btn);
        clickJS(applyNowButton); // JS click ensures interaction even if hidden or overlapped
    }

    // Verify loan application success
    public boolean isLoanApproved() {
        return isDisplayed(confirmationMessage);
    }
}
