package sanity;

import extensions.Verifications;
import io.qameta.allure.Description;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import utilities.CommonOps;
import workflows.MobileFlows;

@Listeners(utilities.Listeners.class)
public class MetricConversionsMobile extends CommonOps {

    // Test for verifying temperature conversion results
    @Test(description = "Test01 - Test temperature conversion results")
    @Description("This Test checks the received answer from converting fahrenheit to celsius")
    public void test01_verifyTemperature() {
        MobileFlows.selectUnits(metricConversionsMain.getTemperature_option(), metricConversionsMain.getFahrenheit_option(), metricConversionsMain.getCelsius_option());
        MobileFlows.FillFromField("90");
        MobileFlows.TapOnConvert();
        Verifications.verifyTextInElement(metricConversionsConversion.getTxt_answer(), "90℉= 32.22222℃");
    }

    // Test for verifying length conversion results
    @Test(description = "Test02 - Test length conversion results")
    @Description("This Test checks the received answer from converting miles to kilometers")
    public void test02_verifyLength() {
        MobileFlows.selectUnits(metricConversionsMain.getLength_option(), metricConversionsMain.getMiles_option(), metricConversionsMain.getKilometers_option());
        MobileFlows.FillFromField("9000");
        MobileFlows.TapOnConvert();
        Verifications.verifyTextInElement(metricConversionsConversion.getTxt_answer(), "9000mi= 14,484.1km");
    }

    // Test for verifying weight conversion results
    @Test(description = "Test03 - Test weight conversion results")
    @Description("This Test checks the received answer from converting kilograms to pounds")
    public void test03_verifyWeight() {
        MobileFlows.selectUnits(metricConversionsMain.getWeight_option(), metricConversionsMain.getKilograms_option(), metricConversionsMain.getPounds_option());
        MobileFlows.FillFromField("75");
        MobileFlows.TapOnConvert();
        Verifications.verifyTextInElement(metricConversionsConversion.getTxt_answer(), "75kg= 165lb 5.54736oz");
    }
}
