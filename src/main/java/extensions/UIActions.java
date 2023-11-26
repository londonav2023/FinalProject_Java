package extensions;

import com.google.common.util.concurrent.Uninterruptibles;
import io.qameta.allure.Step;
import org.openqa.selenium.Alert;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import utilities.CommonOps;

import java.util.ArrayList;
import java.util.concurrent.TimeUnit;

public class UIActions extends CommonOps {

    @Step("Click on Element")
    public static void click(WebElement elem) {
        wait.until(ExpectedConditions.elementToBeClickable(elem));
        elem.click();
    }

    @Step("Get Element Text")
    public static String getElementText(WebElement elem){
        if(elem.getTagName().equalsIgnoreCase("input")){
            return elem.getAttribute("value");
        }
        else {
            return elem.getText();
        }
    }

    @Step("Delete All in Text Element")
    // Function to clear text in an input field
    public static void clearInputField(WebElement elem) {
        // Select all text in the input field
        elem.sendKeys(Keys.chord(Keys.CONTROL, "a"));

        // Delete the selected text
        elem.sendKeys(Keys.DELETE);
    }

    @Step("Update Text Element")
    public static void updateText(WebElement elem, String text) {
        wait.until((ExpectedConditions.visibilityOf(elem)));
        elem.sendKeys(text);
    }

    @Step("Update Text Element as Human")
    public static void updateTextHuman(WebElement elem, String text) {
        wait.until((ExpectedConditions.visibilityOf(elem)));
        for(char ch : text.toCharArray()) {
            Uninterruptibles.sleepUninterruptibly(500, TimeUnit.MILLISECONDS);
            elem.sendKeys(ch + "");
        }
    }

    @Step("Insert Key")
    public static void insertKey(WebElement elem, Keys value) {
        elem.sendKeys(value);
    }

    @Step("Update DropDown Element")
    public static void updateDropDown(WebElement elem, String text) {
        wait.until((ExpectedConditions.visibilityOf(elem)));
        Select dropDown = new Select(elem);
        dropDown.selectByVisibleText(text);
    }

    @Step("Mouse Hover Element")
    public static void mouseHover(WebElement elem1, WebElement elem2) {
        action.moveToElement(elem1).moveToElement(elem2).click().build().perform();
    }

    @Step("Mouse Hover Element")
    public static void mouseHover(WebElement elem1) {
        action.moveToElement(elem1).click().build().perform();
    }

    @Step("Click on OK button to close alert popup")
    public static void alertAccept(){
        Alert popup = driver.switchTo().alert();
        popup.accept();
    }

    @Step("Click on Dismiss button to close alert popup")
    public static void alertDismiss(){
        Alert popup = driver.switchTo().alert();
        popup.dismiss();
    }

    @Step("Enter text in alert popup and click on OK button to close alert popup")
    public static void alertInputAndAccept(String text){
        Alert popup = driver.switchTo().alert();
        popup.sendKeys(text); //Types value on String input on the prompt
        popup.accept();
    }

    @Step("Open new tab/window and Return to old tab/window")
    public static void moveToNewTabAndReturnToOldTab(WebElement elem) {
        String oldTab = driver.getWindowHandle();
        elem.click();
        driver.switchTo().window(oldTab);
    }

    @Step("Open new tab/window and Switch to new tab/window")
    public static void moveToNewTabAndSwitchToNewTab(WebElement elem) {
        elem.click();
        ArrayList<String> newTab = new ArrayList<>(driver.getWindowHandles());
        driver.switchTo().window(newTab.get(1));  // Change focus to new window
    }

    @Step("Switch to iFrame")
    public static void switchToIFrame(WebElement elem) {
        driver.switchTo().frame(elem);
    }

    @Step("Switch back to main (default) content")
    public static void switchToMainContent() {
        driver.switchTo().defaultContent();
    }

    @Step("Change focus to parent context")
    public static void switchToParentFrame() {
        driver.switchTo().parentFrame();
    }

}
