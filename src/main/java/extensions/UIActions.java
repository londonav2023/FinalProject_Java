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

    // Clicks on a web element
    @Step("Click on Element")
    public static void click(WebElement elem) {
        wait.until(ExpectedConditions.elementToBeClickable(elem));
        elem.click();
    }

    // Retrieves text from a web element (handles input fields differently)
    @Step("Get Element Text")
    public static String getElementText(WebElement elem){
        if(elem.getTagName().equalsIgnoreCase("input")){
            return elem.getAttribute("value");
        }
        else {
            return elem.getText();
        }
    }

    // Clears text in an input field
    @Step("Delete All in Text Element")
    public static void clearInputField(WebElement elem) {
        elem.sendKeys(Keys.chord(Keys.CONTROL, "a"));
        elem.sendKeys(Keys.DELETE);
    }

    // Enters text into a web element
    @Step("Update Text Element")
    public static void updateText(WebElement elem, String text) {
        wait.until((ExpectedConditions.visibilityOf(elem)));
        elem.sendKeys(text);
    }

    // Enters text into a web element character by character with a delay, simulating human typing
    @Step("Update Text Element as Human")
    public static void updateTextHuman(WebElement elem, String text) {
        wait.until((ExpectedConditions.visibilityOf(elem)));
        for(char ch : text.toCharArray()) {
            Uninterruptibles.sleepUninterruptibly(500, TimeUnit.MILLISECONDS);
            elem.sendKeys(ch + "");
        }
    }

    // Enters a specific key (like Enter, Escape, etc.) into an element
    @Step("Insert Key")
    public static void insertKey(WebElement elem, Keys value) {
        elem.sendKeys(value);
    }

    // Selects an option from a dropdown element
    @Step("Update DropDown Element")
    public static void updateDropDown(WebElement elem, String text) {
        wait.until((ExpectedConditions.visibilityOf(elem)));
        Select dropDown = new Select(elem);
        dropDown.selectByVisibleText(text);
    }

    // Performs mouse hover actions on web elements
    @Step("Mouse Hover Element")
    public static void mouseHover(WebElement elem1, WebElement elem2) {
        action.moveToElement(elem1).moveToElement(elem2).click().build().perform();
    }

    // Performs mouse hover action on a single web element
    @Step("Mouse Hover Element")
    public static void mouseHover(WebElement elem1) {
        action.moveToElement(elem1).click().build().perform();
    }

    // Accepts an alert popup
    @Step("Click on OK button to close alert popup")
    public static void alertAccept(){
        Alert popup = driver.switchTo().alert();
        popup.accept();
    }

    // Dismisses an alert popup
    @Step("Click on Dismiss button to close alert popup")
    public static void alertDismiss(){
        Alert popup = driver.switchTo().alert();
        popup.dismiss();
    }

    // Inputs text into an alert popup and accepts it
    @Step("Enter text in alert popup and click on OK button to close alert popup")
    public static void alertInputAndAccept(String text){
        Alert popup = driver.switchTo().alert();
        popup.sendKeys(text);
        popup.accept();
    }

    // Handles tab/window switching between new and old tabs/windows
    @Step("Open new tab/window and Return to old tab/window")
    public static void moveToNewTabAndReturnToOldTab(WebElement elem) {
        String oldTab = driver.getWindowHandle();
        elem.click();
        driver.switchTo().window(oldTab);
    }

    // Handles tab/window switching to a new tab/window
    @Step("Open new tab/window and Switch to new tab/window")
    public static void moveToNewTabAndSwitchToNewTab(WebElement elem) {
        elem.click();
        ArrayList<String> newTab = new ArrayList<>(driver.getWindowHandles());
        driver.switchTo().window(newTab.get(1));
    }

    // Switches the driver's focus to an iframe
    @Step("Switch to iFrame")
    public static void switchToIFrame(WebElement elem) {
        driver.switchTo().frame(elem);
    }

    // Reverts the driver's focus back to the main content
    @Step("Switch back to main (default) content")
    public static void switchToMainContent() {
        driver.switchTo().defaultContent();
    }

    // Switches to the parent frame from the current frame
    @Step("Change focus to parent context")
    public static void switchToParentFrame() {
        driver.switchTo().parentFrame();
    }
}
