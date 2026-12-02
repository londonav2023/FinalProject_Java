package utilities;

import io.appium.java_client.MobileDriver;
import org.openqa.selenium.support.PageFactory;
import pageObjects.grafana.AddNewUserPage;
import pageObjects.grafana.EditUserPage;
import pageObjects.grafana.ServerAdminMainPage;
import pageObjects.grafana.ServerAdminMenuPage;
import pageObjects.metricConversions.ConversionPage;


/* ///////// ManagePages Class: For functions to initialize page objects ////////// */
public class ManagePages extends Base{

    /* Grafana: Web and API */
    public static void initGrafana() {
        grafanaLogin = PageFactory.initElements(driver, pageObjects.grafana.LoginPage.class);
        grafanaMain = PageFactory.initElements(driver, pageObjects.grafana.MainPage.class);
        grafanaLeftMenu = PageFactory.initElements(driver, pageObjects.grafana.LeftMenuPage.class);
        grafanaServerAdmin = PageFactory.initElements(driver, ServerAdminMenuPage.class);
        grafanaServerAdminMain = PageFactory.initElements(driver, ServerAdminMainPage.class);
        grafanaAddNewUser = PageFactory.initElements(driver, AddNewUserPage.class);
        grafanaEditUser = PageFactory.initElements(driver, EditUserPage.class);
    }

    /* myfitnesspal: Web */
    /*
    public static void initMyFitness() {
        myFitnessPalMain = PageFactory.initElements(driver, pageObjects.myFitnessPal.MainPage.class);
        myFitnessPalHowCaloriesPopup = PageFactory.initElements(driver, pageObjects.myFitnessPal.HowCaloriesPopup.class);
    }
    */

    /* automationplaygroundone: Web */
    public static void initAutomationOne() {
        automationPlaygroundOneMain = PageFactory.initElements(driver, pageObjects.automationPlaygroundOne.MainPage.class);
        automationPlaygroundOneHowCaloriesPopup = PageFactory.initElements(driver, pageObjects.automationPlaygroundOne.HowCaloriesPopup.class);
    }

    /* SauceDemo: Web and DB */
    public static void initSauceDemo() {
        sauceDemoLogin = PageFactory.initElements(driver, pageObjects.sauceDemo.LoginPage.class);
        sauceDemoMain = PageFactory.initElements(driver, pageObjects.sauceDemo.MainPage.class);
    }

    /* Mortgage: Mobile */
    public static void initMortgage(){
        mortgageMain = new pageObjects.mortgage.MainPage(mobileDriver);
    }

    /* Metric Conversions: Mobile */
    public static void initMetricConversions(){
        metricConversionsMain = new pageObjects.metricConversions.MainPage(mobileDriver);
        metricConversionsConversion = new pageObjects.metricConversions.ConversionPage(mobileDriver);
    }

    /* TodoList: Electron */
    public static void initToDo(){
        todoMain = PageFactory.initElements(driver, pageObjects.todo.MainPage.class);
    }

    /* Calculator: Desktop */
    public static void initCalculator(){
        calcMain = PageFactory.initElements(driver, pageObjects.calculator.MainPage.class);
    }

}
