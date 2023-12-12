package pageObjects.metricConversions;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidElement;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

public class ConversionPage {
    private AppiumDriver mobileDriver;
    public ConversionPage(AppiumDriver mobileDriver) {
        this.mobileDriver = mobileDriver;
        PageFactory.initElements(new AppiumFieldDecorator(mobileDriver), this);
    }
    @AndroidFindBy(id = "arg1")
    private AndroidElement txt_input;

    @AndroidFindBy(id = "button_convert")
    private AndroidElement btn_convert;

    @AndroidFindBy(xpath = "//*[@id='question_and_answer_text']")
    private AndroidElement txt_answer;

    public AndroidElement getTxt_input() {
        return txt_input;
    }

    public AndroidElement getBtn_convert() {
        return btn_convert;
    }

    public AndroidElement getTxt_answer() {
        return txt_answer;
    }
}
