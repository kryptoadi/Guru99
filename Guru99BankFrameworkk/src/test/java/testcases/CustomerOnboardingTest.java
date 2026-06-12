package testcases;

import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import base.BaseTest;
import listeners.TestListener;
import pages.LoginPage;
import pages.NewAccountPage;
import pages.NewCustomerPage;
import utilities.ConfigReader;
import utilities.SharedData;

@Listeners(TestListener.class)
public class CustomerOnboardingTest extends BaseTest {

    @Test(priority = 1)
    public void createCustomerAndAccount() {

        ConfigReader config =
                new ConfigReader();

        LoginPage login =
                new LoginPage(driver);

        login.login(
                config.getUsername(),
                config.getPassword());

        NewCustomerPage customer =
                new NewCustomerPage(driver);

        customer.createCustomer();

        SharedData.customerId =
                customer.getCustomerId();

        System.out.println(
                "Customer ID : "
                + SharedData.customerId);

        NewAccountPage account =
                new NewAccountPage(driver);

        account.createAccount(
                SharedData.customerId);

        SharedData.accountId =
                account.getAccountId();

        System.out.println(
                "Account ID : "
                + SharedData.accountId);
    }
}