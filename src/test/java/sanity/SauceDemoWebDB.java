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
        Verifications.verifyTextInElement(sauceDemoMain.getTxt_app_logo(), "Swag Labs");
    }

    // Test to verify the main header after login using database login details
    @Test(description = "Test02 - Verify Header (DB login)")
    @Description("This Test login verifies the main header (using DB login)")
    public void test02_verifyHeaderDB() {
        WebFlows.loginSauceDB("SELECT username, password FROM Users WHERE id = '3'" );
        Verifications.verifyTextInElement(sauceDemoMain.getTxt_app_logo(), "Swag Labs");
    }

    @Test(description = "Test03 - Verify Count In Products Table")
    @Description("This Test login verifies how many products are in Products table (using DB)")
    public void test03_verifyCountProducts() {
        String resultFromDB = WebFlows.loginDbReturnOneResult("SELECT COUNT(*) FROM Products" );
        Verifications.verifyEqualValues(resultFromDB, "8");
    }

    @Test(description = "Test04 - Verify If Product Is In Products Table")
    @Description("This Test login verifies if product is in Products table (using DB, and the product name: pesek_zman)")
    public void test04_verifyAvailableProduct() {
        String resultFromDB = WebFlows.loginDbReturnOneResult("SELECT product_name FROM Products WHERE product_name = 'pesek_zman'" );
        Verifications.verifyEqualValues(resultFromDB, "pesek_zman");
    }

    @Test(description = "Test04 - Verify If Sum Of Products Is Equal In Products Table")
    @Description("This Test login verifies if sum of three products is equal in Products table (using DB, and the product names: pesek_zman, taami, mekupelet)")
    public void test05_verifySumOfProducts() {
        String resultFromDB = WebFlows.loginDbReturnOneResult("SELECT SUM(price) FROM products WHERE product_name IN ('teami', 'pesek_zman','mekupelet')" );
        Verifications.verifyEqualValues(resultFromDB, "17.3");
    }
}
