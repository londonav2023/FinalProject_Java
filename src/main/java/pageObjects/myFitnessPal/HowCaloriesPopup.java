package pageObjects.myFitnessPal;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;

public class HowCaloriesPopup {
    @FindBy(how = How.XPATH, using = "//div[contains(text(),'Pounds')]")
    public WebElement weight_units_dropdown;

    @FindBy(how = How.XPATH, using = "//li[contains(text(),'Kilograms')]")
    public WebElement kilograms_option;

    @FindBy(how = How.ID, using = ":r0:")
    public WebElement your_weight_field;

    @FindBy(how = How.ID, using = ":r1:")
    public WebElement how_long_field;

    @FindBy(how = How.XPATH, using = "//span[@data-testid='result']")
    public WebElement calories_burned_result;

}
