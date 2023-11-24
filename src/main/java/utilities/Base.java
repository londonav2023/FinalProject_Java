package utilities;

import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.sikuli.script.Screen;
import org.testng.asserts.SoftAssert;
import pageObjects.grafana.AddNewUserPage;
import pageObjects.grafana.EditUserPage;
import pageObjects.grafana.ServerAdminMainPage;
import pageObjects.grafana.ServerAdminMenuPage;
import pageObjects.grafana.*;

public class Base {
    //General
    protected static WebDriverWait wait;
    protected static Actions action;
    protected static SoftAssert softAssert;
    protected static Screen screen;

    // Web
    protected static WebDriver driver;

    // Mobile
    protected static AppiumDriver mobileDriver;
    protected static DesiredCapabilities dc = new DesiredCapabilities();



    // Page objects - Web
    protected static LoginPage grafanaLogin;
    protected static pageObjects.grafana.MainPage grafanaMain;
    protected static LeftMenuPage grafanaLeftMenu;
    protected static ServerAdminMenuPage grafanaServerAdmin;
    protected static ServerAdminMainPage grafanaServerAdminMain;
    protected static AddNewUserPage grafanaAddNewUser;
    protected static EditUserPage grafanaEditUser;
    /* My Pages */
    protected static pageObjects.myFitnessPal.MainPage myFitnessPalMain;
    protected static pageObjects.myFitnessPal.HowCaloriesPopup myFitnessPalHowCaloriesPopup;

    // Page Objects - Mobile
    protected static pageObjects.mortgage.MainPage mortgageMain;
    /* My pages */
    protected static pageObjects.metricConversions.MainPage metricConversionsMain;
    protected static pageObjects.metricConversions.ConversionPage metricConversionsConversion;

}
