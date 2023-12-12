package pageObjects.sauceDemo;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;

public class MainPage {

    @FindBy(how = How.XPATH, using = "//div[@class='app_logo']")
    private WebElement txt_app_logo;

    public WebElement getTxt_app_logo(){
        return txt_app_logo;
    }
}
