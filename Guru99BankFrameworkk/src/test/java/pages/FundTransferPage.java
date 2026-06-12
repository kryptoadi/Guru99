package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class FundTransferPage extends BasePage {

    public FundTransferPage(WebDriver driver) {

        super(driver);
    }

    @FindBy(linkText="Fund Transfer")
    private WebElement transferMenu;

    @FindBy(name="payersaccount")
    private WebElement payer;

    @FindBy(name="payeeaccount")
    private WebElement payee;

    @FindBy(name="ammount")
    private WebElement amount;

    @FindBy(name="desc")
    private WebElement description;

    @FindBy(name="AccSubmit")
    private WebElement submit;

    public void transferFunds(
            String from,
            String to,
            String amt) {

        transferMenu.click();

        payer.sendKeys(from);

        payee.sendKeys(to);

        amount.sendKeys(amt);

        description.sendKeys("Fund Transfer");

        submit.click();
    }
}