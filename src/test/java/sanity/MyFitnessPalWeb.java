package sanity;

import extensions.Verifications;
import io.qameta.allure.Description;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import utilities.CommonOps;
import workflows.WebFlows;

@Listeners(utilities.Listeners.class)
public class MyFitnessPalWeb extends CommonOps {
    @Test(description = "Test01 - Test main header text")
    @Description("This Test verifies the main header")
    public void test01_verifyHeader() {
        WebFlows.closePopup();
        Verifications.verifyTextInElement(myFitnessPalMain.header, "Calories Burned From Exercise");
    }

    @Test(description = "Test02 - Test Number of Results")
    @Description("This Test verifies the number of results for given search value")
    public void test02_verifyNumberOfResults() {
        WebFlows.searchForValue("swimming");
        Verifications.numberOfElements(myFitnessPalMain.results_rows, 10);
    }

    @Test(description = "Test03 - Test Calories burned")
    @Description("This Test verifies the received 'Calories burned' from 'Your Weight' and 'How Long'")
    public void test03_verifyCalories() {
        WebFlows.searchForValue("swimming");
        WebFlows.clickOnLink();
        WebFlows.setupPopup("75", "34");
        Verifications.verifyTextInElement(myFitnessPalHowCaloriesPopup.calories_burned_result, "298");
    }
}
