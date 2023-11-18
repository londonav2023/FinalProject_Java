package sanity;

import extensions.UIActions;
import extensions.Verifications;
import io.qameta.allure.Description;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import utilities.CommonOps;
import workflows.WebFlows;

@Listeners(utilities.Listeners.class)
public class MyFitnessWeb extends CommonOps {
    @Test(description = "Test01 - ")
    @Description("This Test verifies the main header")
    public void test01_verifyHeader() {
        UIActions.click(myFitnessPage.accept_button);
        Verifications.verifyTextInElement(myFitnessPage.header, "Calories Burned From Exercise");
    }
}
