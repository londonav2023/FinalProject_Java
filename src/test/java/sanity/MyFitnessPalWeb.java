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

    // Test to verify the main header text
    @Test(description = "Test01 - Test main header text")
    @Description("This Test verifies the main header")
    public void test01_verifyHeader() {
        WebFlows.closePopup(); // Close any popups if present
        Verifications.verifyTextInElement(myFitnessPalMain.getHeader0(), "Calories Burned From Exercise");
    }

    // Test to verify the number of results for a given search value
    @Test(description = "Test02 - Test Number of Results")
    @Description("This Test verifies the number of results for given search value")
    public void test02_verifyNumberOfResults() {
        WebFlows.searchForValue("swimming"); // Perform a search for "swimming"
        Verifications.numberOfElements(myFitnessPalMain.getResults_rows(), 10); // Verify 10 results are displayed
    }

    // Test to verify the calculated 'Calories burned' based on weight and duration of exercise
    @Test(description = "Test03 - Test Calories burned")
    @Description("This Test verifies the received 'Calories burned' from 'Your Weight' and 'How Long'")
    public void test03_verifyCalories() {
        WebFlows.searchForValue("swimming"); // Perform a search for "swimming"
        WebFlows.clickOnLink(); // Click on a link related to the search
        WebFlows.setupPopup("75", "34"); // Set up weight and duration in a popup
        Verifications.verifyTextInElement(myFitnessPalHowCaloriesPopup.getCalories_burned_result(), "298"); // Verify calculated calories are 298
    }
}
