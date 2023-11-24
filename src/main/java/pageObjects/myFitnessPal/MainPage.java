package pageObjects.myFitnessPal;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;

import java.util.List;

public class MainPage {

    @FindBy(how = How.XPATH, using = "//iframe[@title='SP Consent Message']")
    public WebElement popupIframe;

    @FindBy(how = How.XPATH, using = "//button[@title='ACCEPT']")
    public WebElement accept_button;

    @FindBy(how = How.XPATH, using = "//h1")
    public WebElement header;

    @FindBy(how = How.NAME, using = "searchInput")
    public WebElement search_field;

    @FindBy(how = How.XPATH, using = "//*[contains(@class, 'MuiTypography-root MuiTypography-Body/Regular/LG css-12dz3fe')]")
    public List<WebElement> results_rows;

    @FindBy(how = How.XPATH, using = "//span[contains(text(),'Swimming laps, freestyle, light/moderate effort')]")
    public WebElement link_to_click;

}
