package pageObjects.calculator;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;

public class MainPage {
    @FindBy(how = How.NAME, using = "Clear")
    private WebElement btn_clear;

    @FindBy(how = How.NAME, using = "One")
    private WebElement btn_one;

    @FindBy(how = How.NAME, using = "Two")
    private WebElement btn_two;

    @FindBy(how = How.NAME, using = "Three")
    private WebElement btn_three;

    @FindBy(how = How.NAME, using = "Four")
    private WebElement btn_four;

    @FindBy(how = How.NAME, using = "Five")
    private WebElement btn_five;

    @FindBy(how = How.NAME, using = "Six")
    private WebElement btn_six;

    @FindBy(how = How.NAME, using = "Seven")
    private WebElement btn_seven;

    @FindBy(how = How.NAME, using = "Eight")
    private WebElement btn_eight;

    @FindBy(how = How.NAME, using = "Nine")
    private WebElement btn_nine;

    @FindBy(how = How.NAME, using = "Zero")
    private WebElement btn_zero;

    @FindBy(how = How.NAME, using = "Plus")
    private WebElement btn_plus;

    @FindBy(how = How.NAME, using = "Minus")
    private WebElement btn_minus;


    @FindBy(how = How.NAME, using = "Multiply by")
    private WebElement btn_multiply_by;

    @FindBy(how = How.NAME, using = "Divide by")
    private WebElement btn_divide_by;

    @FindBy(how = How.NAME, using = "Equals")
    private WebElement btn_equals;

    @FindBy(how = How.XPATH, using = "//*[@AutomationId = 'CalculatorResults']")
    private WebElement field_result;

    public WebElement getBtn_clear(){
        return btn_clear;
    }

    public WebElement getBtn_one(){
        return btn_one;
    }

    public WebElement getBtn_two(){
        return btn_two;
    }

    public WebElement getBtn_three(){
        return btn_three;
    }

    public WebElement getBtn_four(){
        return btn_four;
    }

    public WebElement getBtn_five(){
        return btn_five;
    }

    public WebElement getBtn_six(){
        return btn_six;
    }

    public WebElement getBtn_seven(){
        return btn_seven;
    }

    public WebElement getBtn_eight(){
        return btn_eight;
    }

    public WebElement getBtn_nine(){
        return btn_nine;
    }

    public WebElement getBtn_zero(){
        return btn_zero;
    }

    public WebElement getBtn_plus(){
        return btn_plus;
    }

    public WebElement getBtn_minus(){
        return btn_minus;
    }

    public WebElement getBtn_multiply_by(){
        return btn_multiply_by;
    }

    public WebElement getBtn_divide_by(){
        return btn_divide_by;
    }

    public WebElement getBtn_equals(){
        return btn_equals;
    }

    public WebElement getField_result(){
        return field_result;
    }
}
