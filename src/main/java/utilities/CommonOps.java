package utilities;

import com.google.common.util.concurrent.Uninterruptibles;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.remote.AndroidMobileCapabilityType;
import io.appium.java_client.remote.MobileCapabilityType;
import io.appium.java_client.windows.WindowsDriver;
import io.github.bonigarcia.wdm.WebDriverManager;
import io.restassured.RestAssured;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.ie.InternetExplorerDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.opera.OperaDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.sikuli.script.Screen;
import org.testng.annotations.*;
import org.testng.asserts.SoftAssert;
import org.w3c.dom.Document;
import workflows.ElectronFlows;

import java.lang.reflect.Method;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import java.io.File;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.concurrent.TimeUnit;

/* Common Operations Class: Variables and classes from Base class are implemented here in functions */
//intended to have only annotations different from @Test
public class CommonOps extends Base {

    public static String getData (String nodeName) {
        File fXmlFile;
        DocumentBuilderFactory dbFactory;
        DocumentBuilder dBuilder;
        Document doc = null;
        try {
            fXmlFile = new File("./Configuration/DataConfig.xml");
            dbFactory = DocumentBuilderFactory.newInstance();
            dBuilder = dbFactory.newDocumentBuilder();
            doc = dBuilder.parse(fXmlFile);
            doc.getDocumentElement().normalize();
        }
        catch(Exception e) {
            System.out.println("Error reading XML file: " + e);
        }
        finally {
            return doc.getElementsByTagName(nodeName).item(0).getTextContent();
        }
    }
    public static void initBrowser(String browserType){
        if(browserType.equalsIgnoreCase("chrome"))
            driver = initChromeDriver();
        else if(browserType.equalsIgnoreCase("firefox"))
            driver = initFirefoxDriver();
        else if(browserType.equalsIgnoreCase("ie"))
            driver = initIEDriver();
        else if(browserType.equalsIgnoreCase("opera"))
            driver = initOperaDriver();
        else if(browserType.equalsIgnoreCase("edge"))
            driver = initEdgeDriver();
        else
            throw new RuntimeException("Invalid Browser Type");

        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Long.parseLong(getData("Timeout")), TimeUnit.SECONDS);
        wait = new WebDriverWait(driver, Long.parseLong(getData("Timeout")));

        /* ADD INIT FUNCTIONS FOR WEB HERE */

        ManagePages.initGrafana();
        ManagePages.initAutomationOne();
        //ManagePages.initMyFitness();
        ManagePages.initSauceDemo();


        /* END OF INIT FUNCTIONS FOR WEB */


        action = new Actions(driver);
    }

    public static WebDriver initChromeDriver(){
        // Use WebDriverManager by Boni Garcia
        WebDriverManager.chromedriver().setup();
        // Use local webdriver
        //System.setProperty("webdriver.chrome.driver", "C:\\Automation\\Projects\\FinalProject\\Drivers\\chromedriver.exe");
        WebDriver driver = new ChromeDriver();
        return driver;
    }

    public static WebDriver initFirefoxDriver(){
        // Use WebDriverManager by Boni Garcia
        WebDriverManager.firefoxdriver().setup();
        WebDriver driver = new FirefoxDriver();
        return driver;
    }

    public static WebDriver initIEDriver(){
        // Use WebDriverManager by Boni Garcia
        WebDriverManager.iedriver().setup();
        WebDriver driver = new InternetExplorerDriver();
        return driver;
    }

    public static WebDriver initOperaDriver(){
        // Use WebDriverManager by Boni Garcia
        WebDriverManager.operadriver().setup();
        WebDriver driver = new OperaDriver();
        return driver;
    }

    public static WebDriver initEdgeDriver(){
        // Use WebDriverManager by Boni Garcia
        WebDriverManager.edgedriver().setup();
        WebDriver driver = new EdgeDriver();
        return driver;
    }
    public static void initMobile() {
        dc.setCapability(MobileCapabilityType.UDID, getData("UDID"));
        dc.setCapability(AndroidMobileCapabilityType.APP_PACKAGE, getData("AppPackage"));
        dc.setCapability(AndroidMobileCapabilityType.APP_ACTIVITY, getData("AppActivity"));
        try {
            mobileDriver = new AndroidDriver(new URL(getData("AppiumServer")), dc);
        } catch (MalformedURLException e) {
            System.out.println("Can not connect to Appium server, see details: " + e);
        }

        /* ADD INIT FUNCTIONS FOR MOBILE HERE */

        ManagePages.initMortgage();
        ManagePages.initMetricConversions();

        /* END OF INIT FUNCTIONS FOR MOBILE */


        mobileDriver.manage().timeouts().implicitlyWait(Long.parseLong(getData("Timeout")), TimeUnit.SECONDS);
        wait = new WebDriverWait(mobileDriver, Long.parseLong(getData("Timeout")));
        action = new Actions(mobileDriver);
    }

    public static void initAPI() {
        RestAssured.baseURI = getData("urlAPI");

        httpRequest = RestAssured.given(); //For connecting to server without username and password

        /* connecting to server WITH username and password */
        //httpRequest = RestAssured.given().auth().preemptive().basic(getData("UserName"),getData("Password"));
    }

    public static void initElectron() {
        System.setProperty("webdriver.chrome.driver", getData("ElectronDriverPath"));
        ChromeOptions opt = new ChromeOptions();
        opt.setBinary(getData("ElectronAppPath"));
        dc.setCapability("chromeOptions", opt);
        dc.setBrowserName("chrome");
        driver = new ChromeDriver(dc);

        /* ADD INIT FUNCTIONS FOR ELECTRON HERE */

        ManagePages.initToDo();

        /* END OF INIT FUNCTIONS FOR ELECTRON */


        driver.manage().timeouts().implicitlyWait(Long.parseLong(getData("Timeout")), TimeUnit.SECONDS);
        wait = new WebDriverWait(driver, Long.parseLong(getData("Timeout")));
        action = new Actions(driver);
    }

    public static void initDesktop() {
        dc.setCapability("app", getData("CalculatorApp"));
        try {
            driver = new WindowsDriver(new URL(getData("AppiumServerDesktop")), dc);
        } catch (Exception e) {
            System.out.println("Can not Connect to Appium Server, See Details: " + e);
        }
        driver.manage().timeouts().implicitlyWait(Long.parseLong(getData("Timeout")), TimeUnit.SECONDS);
        wait = new WebDriverWait(driver, Long.parseLong(getData("Timeout")));

        /* ADD INIT FUNCTIONS FOR DESKTOP HERE */

        ManagePages.initCalculator();

        /* END OF INIT FUNCTIONS FOR DESKTOP */

    }


    @BeforeClass
    @Parameters({"PlatformName"})
    public void startSession(String PlatformName) {
        platform = PlatformName;
        if(platform.equalsIgnoreCase("web"))
            initBrowser(getData("BrowserName"));
        else if (platform.equalsIgnoreCase("mobile"))
            initMobile();
        else if (platform.equalsIgnoreCase("api"))
            initAPI();
        else if (platform.equalsIgnoreCase("electron"))
            initElectron();
        else if (platform.equalsIgnoreCase("desktop"))
            initDesktop();
        else
            throw new RuntimeException("Invalid platform name");

        softAssert = new SoftAssert();
        screen = new Screen();
        /* For connecting into DB */
        ManageDB.openConnection(getData("DBURL"),getData("DBUserName"),getData("DBPassword"));
    }

    @AfterClass
    public void closeSession() {
        /* For disconnecting from DB */
        ManageDB.closeConnection();
        if(!platform.equalsIgnoreCase("api")) {
            if (!platform.equalsIgnoreCase("mobile")) {
                driver.quit();
            }
            else {
                mobileDriver.quit();
            }
        }
    }

    @Parameters({"url"})
    @AfterMethod
    public void afterMethod(@Optional("") String url) {
        if (platform.equalsIgnoreCase("web")) {
            driver.get(url);
        }
        else if (platform.equalsIgnoreCase("mobile")) {
            mobileDriver.resetApp();
        }
        else if(platform.equalsIgnoreCase("api")) {
                //DO NOTHING
        }
        else if(platform.equalsIgnoreCase("electron")) {
            ElectronFlows.emptyList();
        }
        else {
            //DO NOTHING
        }
    }
    @Parameters({"url"})
    @BeforeMethod
    public void beforeMethod(Method method, @Optional("") String url) {
        if(!url.equals("")) {
            driver.get(url);
        }

        if(!platform.equalsIgnoreCase("api")) {
            try {
                MonteScreenRecorder.startRecord(method.getName());
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

    }

}
