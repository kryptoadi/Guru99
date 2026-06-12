
package pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class WithdrawalPage extends BasePage {

    public WithdrawalPage(WebDriver driver) {
        super(driver);
    }

    public void withdraw(
            String account,
            String amt) {

        WebDriverWait wait =
                new WebDriverWait(
                        driver,
                        Duration.ofSeconds(10));

        wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.linkText("Withdrawal")));

        driver.findElement(
                By.linkText("Withdrawal"))
                .click();

        wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.name("accountno")));

        driver.findElement(
                By.name("accountno"))
                .sendKeys(account);

        driver.findElement(
                By.name("ammount"))
                .sendKeys(amt);

        driver.findElement(
                By.name("desc"))
                .sendKeys("Withdraw");

        driver.findElement(
                By.name("AccSubmit"))
                .click();
    }
}
