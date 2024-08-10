package pageObjects.myFitnessPal;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;

public class HowCaloriesPopup {
    @FindBy(how = How.XPATH, using = "//div[contains(text(),'Pounds')]")
    private WebElement weight_units_dropdown;

    @FindBy(how = How.XPATH, using = "//li[contains(text(),'Kilograms')]")
    private WebElement kilograms_option;

    @FindBy(how = How.ID, using = ":r0:")
    private WebElement your_weight_field;

    @FindBy(how = How.ID, using = ":r1:")
    private WebElement how_long_field;

    @FindBy(how = How.XPATH, using = "//*[contains(@class, 'css-43rjn8')]")
    private WebElement calories_burned_result;

    public WebElement getWeight_units_dropdown() {
        return weight_units_dropdown;
    }

    public WebElement getKilograms_option() {
        return kilograms_option;
    }

    public WebElement getYour_weight_field() {
        return your_weight_field;
    }

    public WebElement getHow_long_field() {
        return how_long_field;
    }

    public WebElement getCalories_burned_result() {
        return calories_burned_result;
    }

}
