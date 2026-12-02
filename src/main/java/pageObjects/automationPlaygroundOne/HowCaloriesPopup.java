package pageObjects.automationPlaygroundOne;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;

public class HowCaloriesPopup {

    @FindBy(how = How.XPATH, using = "//span[contains(text(),'Pounds')]")
    private WebElement weight_units_dropdown;

    @FindBy(how = How.XPATH, using = "//li[contains(text(),'Kilograms')]")
    private WebElement kilograms_option;

    @FindBy(how = How.ID, using = "weight-input")
    private WebElement your_weight_field;

    @FindBy(how = How.ID, using = "duration-input")
    private WebElement how_long_field;

    @FindBy(how = How.XPATH, using = "//span[@data-testid='calc-result-value']")
    private WebElement calories_burned_result;

    @FindBy(how = How.ID, using = "calculate-btn")
    private WebElement calculate_btn;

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

    public WebElement getBtn_calculate() {
        return calculate_btn;
    }

    public WebElement getCalories_burned_result() {
        return calories_burned_result;
    }


}