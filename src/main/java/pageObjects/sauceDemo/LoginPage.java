package pageObjects.sauceDemo;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;

public class LoginPage {

    @FindBy(how = How.ID, using = "user-name")
    private WebElement txt_username;

    @FindBy(how = How.ID, using = "password")
    private WebElement txt_password;

    @FindBy(how = How.ID, using = "login-button")
    private WebElement btn_login;

    public WebElement getTxt_username() {
        return txt_username;
    }

    public WebElement getTxt_password() {
        return txt_password;
    }

    public WebElement getBtn_login() {
        return btn_login;
    }

}
