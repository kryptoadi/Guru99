package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LoginPage extends BasePage {

    public LoginPage(WebDriver driver) {

        super(driver);
    }

    @FindBy(name="uid")
    private WebElement username;

    @FindBy(name="password")
    private WebElement password;

    @FindBy(name="btnLogin")
    private WebElement loginBtn;

    public void login(
            String user,
            String pass) {

        username.clear();
        username.sendKeys(user);

        password.clear();
        password.sendKeys(pass);

        loginBtn.click();
    }
}