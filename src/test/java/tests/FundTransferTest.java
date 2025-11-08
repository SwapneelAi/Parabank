package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.LoginPage;
import pages.TransferFundsPage;
import pages.BasePage;

public class FundTransferTest extends BaseTest {

    @Test
    public void testFundTransfer() {
        LoginPage loginPage = new LoginPage();
        TransferFundsPage transferPage = new TransferFundsPage();

        // Login using previously registered user
        String username = BasePage.getRegisteredUsername();
        String password = "Password123"; // Same as registration
        loginPage.login(username, password);

        // Verify dashboard loaded
        Assert.assertTrue(loginPage.isDashboardLoaded(), "Login failed or dashboard not loaded!");

        // Navigate to Transfer Funds
        transferPage.goToTransferFundsPage();

        // Perform fund transfer (click happens inside transferFunds method)
        String amount = "500";
        String fromAccount = "12345"; // Replace with actual account number or dropdown text
        String toAccount = "67890";   // Replace with actual account number or dropdown text
        transferPage.transferFunds(amount, fromAccount, toAccount);

        // Verify transfer success
        Assert.assertTrue(transferPage.isTransferSuccessful(), "Fund transfer failed!");
    }
}
