package testcases;

import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import base.BaseTest;
import listeners.TestListener;
import pages.LoginPage;
import utilities.ConfigReader;
import utilities.RetryAnalyzer;

@Listeners(TestListener.class)
public class LoginTest extends BaseTest {

    @Test(
      retryAnalyzer =
      RetryAnalyzer.class)

    public void verifyLogin() {

        ConfigReader config =
                new ConfigReader();

        LoginPage login =
                new LoginPage(driver);

        login.login(
                config.getUsername(),
                config.getPassword());

        Assert.assertEquals(
                driver.getTitle(),
                "Guru99 Bank Manager HomePage");
    }
}