package pageObjects.myFitnessPage;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;

public class MyFitnessPage {

    @FindBy(how = How.XPATH, using = "//html/body/div[2]/div/div/div/button")
    public WebElement accept_button;

    @FindBy(how = How.XPATH, using = "//h1")
    public WebElement header;

    @FindBy(how = How.XPATH, using = "//div[contains(text(),'9Round')]")
    public WebElement choose_exercise;


}
