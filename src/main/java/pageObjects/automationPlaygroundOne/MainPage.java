package pageObjects.automationPlaygroundOne;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;

import java.util.List;

public class MainPage {

    @FindBy(how = How.XPATH, using = "//h1")
    private WebElement header;

    @FindBy(how = How.ID, using = "search-input")
    private WebElement search_field;

    @FindBy(how = How.XPATH, using = "//li[@class='result']")
    private List<WebElement> results_rows;

    @FindBy(how = How.ID, using = "result-SW-02")
    private WebElement link_to_click;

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
