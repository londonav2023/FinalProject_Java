package sanity;

import extensions.Verifications;
import io.qameta.allure.Description;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import utilities.CommonOps;
import workflows.DesktopFlows;
import workflows.ElectronFlows;

@Listeners(utilities.Listeners.class)
public class CalculatorDesktop extends CommonOps {

    @Test(description = "Test01 - Verify Addition Command")
    @Description("This Test Verifies the Addition Command")
    public void test01_verifyAdditionCommand() {
        DesktopFlows.calculateAddition();
        Verifications.verifyTextInElement(calcMain.field_result, "Display is 9");
    }

    @Test(description = "Test02 - Verify Subtraction Command")
    @Description("This Test Verifies the Subtraction Command")
    public void test02_verifySubtractionCommand() {
        DesktopFlows.calculateSubtraction();
        Verifications.verifyTextInElement(calcMain.field_result, "Display is 2");
    }

    @Test(description = "Test03 - Verify Multiply By Command")
    @Description("This Test Verifies the Multiply By Command")
    public void test03_verifyMultiplyByCommand() {
        DesktopFlows.calculateMultiplyBy();
        Verifications.verifyTextInElement(calcMain.field_result, "Display is 54");
    }

    @Test(description = "Test04 - Verify Divide By Command")
    @Description("This Test Verifies the Divide By Command")
    public void test04_verifyDivideByCommand() {
        DesktopFlows.calculateDivideBy();
        Verifications.verifyTextInElement(calcMain.field_result, "Display is 4");
    }
}
