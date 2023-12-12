package pageObjects.myFitnessPal;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;

import java.util.List;

public class MainPage {

    @FindBy(how = How.XPATH, using = "//iframe[@title='SP Consent Message']")
    private WebElement popupIframe;

    @FindBy(how = How.XPATH, using = "//button[@title='ACCEPT']")
    private WebElement accept_button;

    @FindBy(how = How.XPATH, using = "//h1")
    private WebElement header;

    @FindBy(how = How.NAME, using = "searchInput")
    private WebElement search_field;

    @FindBy(how = How.XPATH, using = "//*[contains(@class, 'MuiTypography-root MuiTypography-Body/Regular/LG css-12dz3fe')]")
    private List<WebElement> results_rows;

    @FindBy(how = How.XPATH, using = "//span[contains(text(),'Swimming laps, freestyle, light/moderate effort')]")
    private WebElement link_to_click;

    public WebElement getPopupIframe() {
        return popupIframe;
    }

    public WebElement getAccept_button() {
        return accept_button;
    }

    public WebElement getHeader0() {
        return header;
    }

    public WebElement getSearch_field() {
        return search_field;
    }

    public List<WebElement> getResults_rows() {
        return results_rows;
    }

    public WebElement getLink_to_click() {
        return link_to_click;
    }

}
