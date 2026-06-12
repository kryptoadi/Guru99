package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class DepositPage extends BasePage {

    public DepositPage(WebDriver driver) {

        super(driver);
    }

    @FindBy(linkText="Deposit")
    private WebElement depositMenu;

    @FindBy(name="accountno")
    private WebElement accountNo;

    @FindBy(name="ammount")
    private WebElement amount;

    @FindBy(name="desc")
    private WebElement description;

    @FindBy(name="AccSubmit")
    private WebElement submit;

    public void deposit(
            String account,
            String amt) {

        depositMenu.click();

        accountNo.sendKeys(account);

        amount.sendKeys(amt);

        description.sendKeys("Deposit");

        submit.click();
    }
}