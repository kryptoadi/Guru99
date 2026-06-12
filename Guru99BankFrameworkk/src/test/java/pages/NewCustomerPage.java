package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class NewCustomerPage extends BasePage {

    public NewCustomerPage(WebDriver driver) {

        super(driver);
    }

    @FindBy(linkText="New Customer")
    private WebElement newCustomer;

    @FindBy(name="name")
    private WebElement customerName;

    @FindBy(xpath="//input[@value='m']")
    private WebElement gender;

    @FindBy(name="dob")
    private WebElement dob;

    @FindBy(name="addr")
    private WebElement address;

    @FindBy(name="city")
    private WebElement city;

    @FindBy(name="state")
    private WebElement state;

    @FindBy(name="pinno")
    private WebElement pin;

    @FindBy(name="telephoneno")
    private WebElement mobile;

    @FindBy(name="emailid")
    private WebElement email;

    @FindBy(name="password")
    private WebElement password;

    @FindBy(name="sub")
    private WebElement submit;

    public void createCustomer() {

        newCustomer.click();

        customerName.sendKeys("Aditya");

        gender.click();

        dob.sendKeys("01011998");

        address.sendKeys("Hyderabad");

        city.sendKeys("Hyderabad");

        state.sendKeys("Telangana");

        pin.sendKeys("500001");

        mobile.sendKeys("9876543210");

        email.sendKeys(
                "user"
                + System.currentTimeMillis()
                + "@gmail.com");

        password.sendKeys("Test@123");

        submit.click();
    }
    public String getCustomerId() {

        try {

            Thread.sleep(3000);

        } catch(Exception e) {

            e.printStackTrace();
        }

        String customerId =
                driver.findElement(
                        By.xpath(
                        "/html/body/table/tbody/tr/td/table/tbody/tr[4]/td[2]"))
                        .getText();

        System.out.println(
                "Generated Customer ID = "
                + customerId);

        return customerId;
    }

    public String getAccountId() {

        try {

            Thread.sleep(3000);

        } catch(Exception e) {

            e.printStackTrace();
        }

        String accountId =
                driver.findElement(
                        By.xpath(
                        "/html/body/table/tbody/tr/td/table/tbody/tr[4]/td[2]"))
                        .getText();

        System.out.println(
                "Generated Account ID = "
                + accountId);

        return accountId;
    }
}