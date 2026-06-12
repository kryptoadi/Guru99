package testcases;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.DepositPage;
import pages.LoginPage;
import pages.WithdrawalPage;
import utilities.ConfigReader;
import utilities.SharedData;

public class TransactionTest extends BaseTest {

    @Test(priority = 2)
    public void depositAndWithdraw() throws Exception {

        Assert.assertNotNull(
                SharedData.accountId,
                "Account ID not generated");

        ConfigReader config =
                new ConfigReader();

        LoginPage login =
                new LoginPage(driver);

        login.login(
                config.getUsername(),
                config.getPassword());

        DepositPage deposit =
                new DepositPage(driver);

        deposit.deposit(
                SharedData.accountId,
                "500");
        Thread.sleep(3000);

        WithdrawalPage withdraw =
                new WithdrawalPage(driver);

        withdraw.withdraw(
                SharedData.accountId,
                "200");
    }
}