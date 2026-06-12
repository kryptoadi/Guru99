
package base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class DriverFactory {

    private DriverFactory() {}

    public static WebDriver driver;

    public static WebDriver initializeDriver(
            String browser) {

        switch(browser.toLowerCase()) {

            case "chrome":

                WebDriverManager
                        .chromedriver()
                        .setup();

                driver =
                        new ChromeDriver();

                break;

            case "edge":

                WebDriverManager
                        .edgedriver()
                        .setup();

                driver =
                        new EdgeDriver();

                break;

            case "firefox":

                WebDriverManager
                        .firefoxdriver()
                        .setup();

                driver =
                        new FirefoxDriver();

                break;

            default:

                WebDriverManager
                        .chromedriver()
                        .setup();

                driver =
                        new ChromeDriver();
        }

        driver.manage()
                .window()
                .maximize();

        return driver;
    }
}

