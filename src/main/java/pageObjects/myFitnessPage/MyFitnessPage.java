package pageObjects.myFitnessPage;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;

public class MyFitnessPage {

    @FindBy(how = How.XPATH, using = "//iframe[@title='SP Consent Message']")
    public WebElement popupIframe;

    @FindBy(how = How.XPATH, using = "//button[@title='ACCEPT']")
    public WebElement accept_button;

    @FindBy(how = How.XPATH, using = "//h1")
    public WebElement header;

    @FindBy(how = How.XPATH, using = "//div[contains(text(),'9Round')]")
    public WebElement choose_exercise;

    @FindBy(how = How.NAME, using = "searchInput")
    public WebElement search_field;

    @FindBy(how = How.XPATH, using = "//span[contains(text(),'Swimming laps, freestyle, light/moderate effort')]")
    public WebElement link_to_click;

    @FindBy(how = How.XPATH, using = "//div[contains(text(),'Pounds')]")
    public WebElement weight_units_dropdown;


}
