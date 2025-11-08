package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.LoginPage;
import pages.LoanRequestPage;
import pages.BasePage;

public class LoanApplicationTest extends BaseTest {

    @Test
    public void testLoanApplication() throws InterruptedException {
        LoginPage loginPage = new LoginPage();
        LoanRequestPage loanPage = new LoanRequestPage();

        // Login using previously registered user
        String username = BasePage.getRegisteredUsername();
        String password = "Password123"; // Same as registration
        loginPage.login(username, password);

        // Verify dashboard loaded
        Assert.assertTrue(loginPage.isDashboardLoaded(), "Login failed or dashboard not loaded!");

        // Navigate to Request Loan
        loanPage.goToRequestLoanPage();

        // Apply for loan
        String amount = "5000";
        String downPayment = "500";
        String fromAccount = "12345"; // Replace with actual account number or dropdown text
        loanPage.applyForLoan(amount, downPayment, fromAccount);

        // Verify loan application success
        Assert.assertTrue(loanPage.isLoanApproved(), "Loan application failed!");
    }
}