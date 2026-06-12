package testcases;

import org.testng.annotations.Test;

import base.BaseTest;
import pages.FundTransferPage;
import pages.LoginPage;
import utilities.ConfigReader;

public class FundTransferTest
        extends BaseTest {

    @Test

    public void transferFunds() {

        ConfigReader config =
                new ConfigReader();

        LoginPage login =
                new LoginPage(driver);

        login.login(
                config.getUsername(),
                config.getPassword());

        FundTransferPage transfer =
                new FundTransferPage(driver);

        transfer.transferFunds(
                "12345",
                "54321",
                "1000");
    }
}