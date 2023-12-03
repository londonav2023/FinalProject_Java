package extensions;

import io.appium.java_client.TouchAction;
import io.appium.java_client.MobileElement;
import io.appium.java_client.MultiTouchAction;
import io.appium.java_client.android.AndroidElement;
import io.appium.java_client.touch.TapOptions;
import io.appium.java_client.touch.WaitOptions;
import io.appium.java_client.touch.offset.ElementOption;
import io.appium.java_client.touch.offset.PointOption;
import io.qameta.allure.Step;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import io.appium.java_client.touch.LongPressOptions;
import utilities.CommonOps;


import java.time.Duration;

import static io.appium.java_client.touch.TapOptions.tapOptions;
import static io.appium.java_client.touch.WaitOptions.waitOptions;
import static io.appium.java_client.touch.offset.ElementOption.element;
import static io.appium.java_client.touch.offset.PointOption.point;
import static java.time.Duration.ofMillis;
import static java.time.Duration.ofSeconds;

public class MobileActions extends CommonOps {

    // Update text in a mobile element
    @Step("Update Text Element")
    public static void updateText(MobileElement elem, String text) {
        wait.until((ExpectedConditions.visibilityOf(elem)));
        elem.sendKeys(text);
    }

    // Perform a tap action on a mobile element
    @Step("Tap on Element")
    public static void tap(MobileElement elem) {
        wait.until(ExpectedConditions.elementToBeClickable(elem));
        TouchAction action = new TouchAction(mobileDriver);
        action.tap((new TapOptions())
                .withElement(element(elem)))
                .perform();
    }

    // Perform a double-tap action on a mobile element
    @Step("Double-tap on Element")
    public static void doubleTap(MobileElement elem) {
        wait.until(ExpectedConditions.elementToBeClickable(elem));
        TouchAction action = new TouchAction(mobileDriver);
        action.tap(TapOptions.tapOptions().withElement(ElementOption.element(elem)))
                .waitAction(WaitOptions.waitOptions(Duration.ofMillis(200)))
                .tap(TapOptions.tapOptions().withElement(ElementOption.element(elem)))
                .perform();
    }

    // Perform a tap action on a mobile element for a specific duration
    @Step("Tap on element for 250 milliseconds")
    public static void tapByElement (MobileElement elem) {
        new TouchAction(mobileDriver)
                .tap(tapOptions().withElement(element(elem)))
                .waitAction(waitOptions(ofMillis(250))).perform();
    }

    // Perform a swipe action in a specified direction
    @Step("Swipe")
    public static void swipe(Direction dir) {
        System.out.println("swipeScreen(): dir: '" + dir + "'"); // always log your actions

        // Animation default time:
        //  - Android: 300 ms
        //  - iOS: 200 ms
        // final value depends on your app and could be greater
        final int ANIMATION_TIME = 200; // ms

        final int PRESS_TIME = 200; // ms

        int edgeBorder = 10; // better avoid edges
        PointOption pointOptionStart, pointOptionEnd;

        // init screen variables
        Dimension dims = driver.manage().window().getSize();

        // init start point = center of screen
        pointOptionStart = point(dims.width / 2, dims.height / 2);

        switch (dir) {
            case DOWN: // center of footer
                pointOptionEnd = point(dims.width / 2, dims.height - edgeBorder);
                break;
            case UP: // center of header
                pointOptionEnd = point(dims.width / 2, edgeBorder);
                break;
            case LEFT: // center of left side
                pointOptionEnd = point(edgeBorder, dims.height / 2);
                break;
            case RIGHT: // center of right side
                pointOptionEnd = point(dims.width - edgeBorder, dims.height / 2);
                break;
            default:
                throw new IllegalArgumentException("swipeScreen(): dir: '" + dir + "' NOT supported");
        }

        // execute swipe using TouchAction
        try {
            new TouchAction(mobileDriver)
                    .press(pointOptionStart)
                    // a bit more reliable when we add small wait
                    .waitAction(waitOptions(ofMillis(PRESS_TIME)))
                    .moveTo(pointOptionEnd)
                    .release().perform();
        } catch (Exception e) {
            System.err.println("swipeScreen(): TouchAction FAILED\n" + e.getMessage());
            return;
        }

        // always allow swipe action to complete
        try {
            Thread.sleep(ANIMATION_TIME);
        } catch (InterruptedException e) {
            // ignore
        }
    }

    // Perform a pinch action on a mobile element
    @Step("Pinch Element")
    public static void pinch(MobileElement elem) {
        wait.until(ExpectedConditions.visibilityOf(elem));
        int x = elem.getLocation().getX() + elem.getSize().getWidth() / 2;
        int y = elem.getLocation().getY() + elem.getSize().getHeight() / 2;
        TouchAction finger1 = new TouchAction(mobileDriver);
        finger1.press(new ElementOption()
                        .withElement(elem).withCoordinates(x, y - 100))
                        .moveTo(new ElementOption().withElement(elem).withCoordinates(x, y - 10));
        TouchAction finger2 = new TouchAction(mobileDriver);
        finger2.press(new ElementOption()
                .withElement(elem).withCoordinates(x, y + 100))
                .moveTo(new ElementOption().withElement(elem).withCoordinates(x, y + 10));

        MultiTouchAction action = new MultiTouchAction(mobileDriver);
        action.add(finger1).add(finger2).perform();
    }

    // Perform a zoom action on a mobile element
    @Step("Zoom Element")
    public static void zoom(MobileElement elem) {
        wait.until(ExpectedConditions.visibilityOf(elem));
        int x = elem.getLocation().getX() + elem.getSize().getWidth() / 2;
        int y = elem.getLocation().getY() + elem.getSize().getHeight() / 2;
        TouchAction finger1 = new TouchAction(mobileDriver);
        finger1.press(new ElementOption()
                        .withElement(elem).withCoordinates(x, y - 10))
                .moveTo(new ElementOption().withElement(elem).withCoordinates(x, y - 100));
        TouchAction finger2 = new TouchAction(mobileDriver);
        finger2.press(new ElementOption()
                        .withElement(elem).withCoordinates(x, y + 10))
                .moveTo(new ElementOption().withElement(elem).withCoordinates(x, y + 100));

        MultiTouchAction action = new MultiTouchAction(mobileDriver);
        action.add(finger1).add(finger2).perform();
    }

    // Perform a drag and drop action between two mobile elements
    @Step("Drag and Drop Element")
    public static void dragAndDrop(MobileElement start, MobileElement finish) {
        TouchAction action = new TouchAction(mobileDriver);
        action.press(new ElementOption()
                        .withElement(start))
                .moveTo(new ElementOption().withElement(finish))
                .release()
                .perform();
    }

    // Perform a long press action on a mobile element
    @Step("Long Press Element")
    public static void longPress(MobileElement elem, int duration) {
        TouchAction action = new TouchAction(mobileDriver);
        action.longPress(new LongPressOptions()
                        .withElement(element(elem))
                        .withDuration(ofSeconds(duration)))
                .perform();
    }


    // Perform a tap action on the specified coordinates
    @Step("Tap by coordinates")
    public static void tapByCoordinates (int x,  int y) {
        new TouchAction(mobileDriver)
                .tap(point(x,y))
                .waitAction(waitOptions(ofMillis(250))).perform();
    }

    // Perform a press action on the specified element for a specific duration
    @Step("Press by element")
    public static void pressByElement (MobileElement elem, long seconds) {
        new TouchAction(mobileDriver)
                .press(element(elem))
                .waitAction(waitOptions(ofSeconds(seconds)))
                .release()
                .perform();
    }

    // Perform a press action on the specified coordinates for a specific duration
    @Step("Press by coordinates")
    public static void pressByCoordinates (int x, int y, long seconds) {
        new TouchAction(mobileDriver)
                .press(point(x,y))
                .waitAction(waitOptions(ofSeconds(seconds)))
                .release()
                .perform();
    }

    // Perform a horizontal swipe action based on percentages of the screen dimensions
    @Step("Horizontal Swipe by percentages")
    public static void horizontalSwipeByPercentage (double startPercentage, double endPercentage, double anchorPercentage) {
        Dimension size = mobileDriver.manage().window().getSize();
        int anchor = (int) (size.height * anchorPercentage);
        int startPoint = (int) (size.width * startPercentage);
        int endPoint = (int) (size.width * endPercentage);

        new TouchAction(mobileDriver)
                .press(point(startPoint, anchor))
                .waitAction(waitOptions(ofMillis(1000)))
                .moveTo(point(endPoint, anchor))
                .release().perform();
    }

    // Perform a vertical swipe action based on percentages of the screen dimensions
    @Step("Vertical Swipe by percentages")
    public static void verticalSwipeByPercentages(double startPercentage, double endPercentage, double anchorPercentage) {
        Dimension size = mobileDriver.manage().window().getSize();
        int anchor = (int) (size.width * anchorPercentage);
        int startPoint = (int) (size.height * startPercentage);
        int endPoint = (int) (size.height * endPercentage);

        new TouchAction(mobileDriver)
                .press(point(anchor, startPoint))
                .waitAction(waitOptions(ofMillis(1000)))
                .moveTo(point(anchor, endPoint))
                .release().perform();
    }

    // Perform a swipe action from one element to another
    @Step("Swipe by elements")
    public static void swipeByElements (MobileElement elem1, MobileElement elem2) {
        int startX = elem1.getLocation().getX() + (elem1.getSize().getWidth() / 2);
        int startY = elem1.getLocation().getY() + (elem1.getSize().getHeight() / 2);

        int endX = elem2.getLocation().getX() + (elem2.getSize().getWidth() / 2);
        int endY = elem2.getLocation().getY() + (elem2.getSize().getHeight() / 2);

        new TouchAction(mobileDriver)
                .press(point(startX,startY))
                .waitAction(waitOptions(ofMillis(1000)))
                .moveTo(point(endX, endY))
                .release().perform();
    }

    // Perform a multitouch action using an Android element
    @Step("Multitouch action by using an android element")
    public static void multiTouchByElement (MobileElement elem) {
        TouchAction press = new TouchAction(mobileDriver)
                .press(element(elem))
                .waitAction(waitOptions(ofSeconds(1)))
                .release();

        new MultiTouchAction(mobileDriver)
                .add(press)
                .perform();
    }


    public enum Direction {
        UP,
        DOWN,
        LEFT,
        RIGHT;
    }
}
