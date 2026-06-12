package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class NewAccountPage extends BasePage {

    public NewAccountPage(WebDriver driver) {

        super(driver);
    }

    @FindBy(linkText="New Account")
    private WebElement newAccount;

    @FindBy(name="cusid")
    private WebElement customerId;

    @FindBy(name="inideposit")
    private WebElement initialDeposit;

    @FindBy(name="button2")
    private WebElement submit;

    public void createAccount(
            String custId) {

        newAccount.click();

        customerId.sendKeys(custId);

        initialDeposit.sendKeys("5000");

        submit.click();
    }

    public String getAccountId() {

        return driver.findElement(
                By.xpath(
                "//td[text()='Account ID']/following-sibling::td"))
                .getText();
    }
}