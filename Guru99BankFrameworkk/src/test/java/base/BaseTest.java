
package base;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;

import utilities.ConfigReader;

public class BaseTest {

    public static WebDriver driver;

    protected ConfigReader config;

    @BeforeSuite
    public void beforeSuite() {

        System.out.println(
                "===== BEFORE SUITE =====");
    }

    @AfterSuite
    public void afterSuite() {

        System.out.println(
                "===== AFTER SUITE =====");
    }

    @BeforeClass
    public void beforeClass() {

        System.out.println(
                "===== BEFORE CLASS =====");
    }

    @AfterClass
    public void afterClass() {

        System.out.println(
                "===== AFTER CLASS =====");
    }

    @BeforeMethod
    public void setup() {

        config =
                new ConfigReader();

        driver =
                DriverFactory
                .initializeDriver(
                        config.getBrowser());

        driver.get(
                config.getUrl());
    }

    @AfterMethod
    public void tearDown() {

        if(driver != null) {

            driver.quit();
        }
    }
}
