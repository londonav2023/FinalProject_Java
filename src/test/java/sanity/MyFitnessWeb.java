package sanity;

import extensions.Verifications;
import io.qameta.allure.Description;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import utilities.CommonOps;
import workflows.WebFlows;

@Listeners(utilities.Listeners.class)
public class MyFitnessWeb extends CommonOps {
    @Test(description = "Test01 - Test main header text")
    @Description("This Test verifies the main header")
    public void test01_verifyHeader() {
        WebFlows.closePopup();
        Verifications.verifyEqualValues(WebFlows.getHeaderTitle(), "Calories Burned From Exercise");
    }

    @Test(description = "Test02 - Test Calories burned")
    @Description("This Test verifies the received Calories burned from Weight and How Long")
    public void test02_verifyCalories() throws InterruptedException {
        WebFlows.searchForValue();
        WebFlows.clickOnLink();
        WebFlows.setupPopup();

    }
}
