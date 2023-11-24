package pageObjects.metricConversions;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidElement;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import org.openqa.selenium.support.PageFactory;

public class MainPage {

    private AppiumDriver mobileDriver;
    public MainPage(AppiumDriver mobileDriver) {
        this.mobileDriver = mobileDriver;
        PageFactory.initElements(new AppiumFieldDecorator(mobileDriver), this);
    }

    /* First Level Options */
    @AndroidFindBy(xpath = "//*[@text='Temperature']")
    public AndroidElement temperature_option;

    @AndroidFindBy(xpath = "//*[@text='Length']")
    public AndroidElement length_option;

    @AndroidFindBy(xpath = "//*[@text='Weight']")
    public AndroidElement weight_option;

    /* Second Level Options */
    @AndroidFindBy(xpath = "//*[@text='Fahrenheit']")
    public AndroidElement fahrenheit_option;

    @AndroidFindBy(xpath = "//*[@text='Celsius']")
    public AndroidElement celsius_option;

    @AndroidFindBy(xpath = "//*[@text='Miles']")
    public AndroidElement miles_option;

    @AndroidFindBy(xpath = "//*[@text='Kilometers']")
    public AndroidElement kilometers_option;

    @AndroidFindBy(xpath = "//*[@text='Kilograms']")
    public AndroidElement kilograms_option;

    @AndroidFindBy(xpath = "//*[@text='Pounds']")
    public AndroidElement pounds_option;


}
