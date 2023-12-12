package pageObjects.metricConversions;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidElement;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import org.aspectj.weaver.ast.And;
import org.openqa.selenium.support.PageFactory;

public class MainPage {

    private AppiumDriver mobileDriver;
    public MainPage(AppiumDriver mobileDriver) {
        this.mobileDriver = mobileDriver;
        PageFactory.initElements(new AppiumFieldDecorator(mobileDriver), this);
    }

    /* First Level Options */
    @AndroidFindBy(xpath = "//*[@text='Temperature']")
    private AndroidElement temperature_option;

    @AndroidFindBy(xpath = "//*[@text='Length']")
    private AndroidElement length_option;

    @AndroidFindBy(xpath = "//*[@text='Weight']")
    private AndroidElement weight_option;

    /* Second Level Options */
    @AndroidFindBy(xpath = "//*[@text='Fahrenheit']")
    private AndroidElement fahrenheit_option;

    @AndroidFindBy(xpath = "//*[@text='Celsius']")
    private AndroidElement celsius_option;

    @AndroidFindBy(xpath = "//*[@text='Miles']")
    private AndroidElement miles_option;

    @AndroidFindBy(xpath = "//*[@text='Kilometers']")
    private AndroidElement kilometers_option;

    @AndroidFindBy(xpath = "//*[@text='Kilograms']")
    private AndroidElement kilograms_option;

    @AndroidFindBy(xpath = "//*[@text='Pounds']")
    private AndroidElement pounds_option;

    public AndroidElement getTemperature_option() {
        return temperature_option;
    }

    public AndroidElement getLength_option() {
        return length_option;
    }

    public AndroidElement getWeight_option() {
        return weight_option;
    }

    public AndroidElement getFahrenheit_option() {
        return fahrenheit_option;
    }

    public AndroidElement getCelsius_option() {
        return celsius_option;
    }

    public AndroidElement getMiles_option() {
        return miles_option;
    }

    public AndroidElement getKilometers_option() {
        return kilometers_option;
    }

    public AndroidElement getKilograms_option() {
        return kilograms_option;
    }

    public AndroidElement getPounds_option() {
        return pounds_option;
    }


}
