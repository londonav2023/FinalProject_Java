package pageObjects.metricConversions;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidElement;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import org.openqa.selenium.support.PageFactory;

public class ConversionPage {
    private AppiumDriver mobileDriver;
    public ConversionPage(AppiumDriver mobileDriver) {
        this.mobileDriver = mobileDriver;
        PageFactory.initElements(new AppiumFieldDecorator(mobileDriver), this);
    }
    @AndroidFindBy(id = "arg1")
    public AndroidElement txt_input;

    @AndroidFindBy(id = "button_convert")
    public AndroidElement btn_convert;

    @AndroidFindBy(xpath = "//*[@id='question_and_answer_text']")
    public AndroidElement txt_answer;
}
