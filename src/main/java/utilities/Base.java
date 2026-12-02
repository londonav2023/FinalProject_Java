package utilities;

import io.appium.java_client.AppiumDriver;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import org.json.simple.JSONObject;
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

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

/* Base Class: Stores all variables and classes to be implemented in child classes */
public class Base {
    //General
    protected static WebDriverWait wait;
    protected static Actions action;
    protected static SoftAssert softAssert;
    protected static Screen screen;
    protected static String platform;
    protected static String url;

    // Web
    protected static WebDriver driver;

    // Mobile
    protected static AppiumDriver mobileDriver;
    protected static DesiredCapabilities dc = new DesiredCapabilities();

    // Rest API
    protected static RequestSpecification httpRequest;
    protected static Response response;
    protected static JSONObject params = new JSONObject();
    protected static JsonPath jp;

    // Database
    protected static Connection con;
    protected static Statement stmt;
    protected static ResultSet rs;

    // Page objects - Web
    protected static LoginPage grafanaLogin;
    protected static pageObjects.grafana.MainPage grafanaMain;
    protected static LeftMenuPage grafanaLeftMenu;
    protected static ServerAdminMenuPage grafanaServerAdmin;
    protected static ServerAdminMainPage grafanaServerAdminMain;
    protected static AddNewUserPage grafanaAddNewUser;
    protected static EditUserPage grafanaEditUser;
    /* My Pages */
    //protected static pageObjects.myFitnessPal.MainPage myFitnessPalMain;
    //protected static pageObjects.myFitnessPal.HowCaloriesPopup myFitnessPalHowCaloriesPopup;

    protected static pageObjects.automationPlaygroundOne.MainPage automationPlaygroundOneMain;
    protected static pageObjects.automationPlaygroundOne.HowCaloriesPopup automationPlaygroundOneHowCaloriesPopup;

    protected static pageObjects.sauceDemo.LoginPage sauceDemoLogin;

    protected static pageObjects.sauceDemo.MainPage sauceDemoMain;

    // Page Objects - Mobile
    protected static pageObjects.mortgage.MainPage mortgageMain;
    /* My pages */
    protected static pageObjects.metricConversions.MainPage metricConversionsMain;
    protected static pageObjects.metricConversions.ConversionPage metricConversionsConversion;

    // Page Objects - Electron
    protected static pageObjects.todo.MainPage todoMain;

    // Page Objects - Desktop
    protected static pageObjects.calculator.MainPage calcMain;

}
