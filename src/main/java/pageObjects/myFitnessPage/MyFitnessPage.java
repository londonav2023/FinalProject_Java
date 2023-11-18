package pageObjects.myFitnessPage;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;

public class MyFitnessPage {
    @FindBy(how = How.NAME, using = "user")
    public WebElement txt_username;

}
