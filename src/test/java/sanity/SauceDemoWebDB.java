package sanity;

import extensions.Verifications;
import io.qameta.allure.Description;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import utilities.CommonOps;
import workflows.WebFlows;

@Listeners(utilities.Listeners.class)
public class SauceDemoWebDB extends CommonOps {

    // Test to verify the main header after login using standard credentials
    @Test(description = "Test01 - Verify Header")
    @Description("This Test login verifies the main header")
    public void test01_verifyHeader() {
        WebFlows.loginSauce("standard_user","secret_sauce" );
        Verifications.verifyTextInElement(sauceDemoMain.txt_app_logo, "Swag Labs");
    }

    // Test to verify the main header after login using database login details
    @Test(description = "Test02 - Verify Header (DB login)")
    @Description("This Test login verifies the main header (using DB login)")
    public void test02_verifyHeaderDB() {
        WebFlows.loginSauceDB("SELECT username, password FROM Users WHERE id = '3'" );
        Verifications.verifyTextInElement(sauceDemoMain.txt_app_logo, "Swag Labs");
    }
}
