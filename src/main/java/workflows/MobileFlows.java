package workflows;

import extensions.MobileActions;
import io.appium.java_client.android.AndroidElement;
import io.qameta.allure.Step;
import utilities.CommonOps;

public class MobileFlows extends CommonOps {
    /* My mobile flows */
    @Step("Business Flow: Select Units: Select From, Select To")
    public static void selectUnits(AndroidElement unit, AndroidElement from, AndroidElement to) {
        MobileActions.tap(unit);
        MobileActions.tap(from);
        MobileActions.tap(to);
    }

    @Step("Business Flow: Fill in From")
    public static void FillFromField(String textToEnter) {
        MobileActions.updateText(metricConversionsConversion.getTxt_input(), textToEnter);
    }

    @Step("Business Flow: Tap on Convert button")
    public static void TapOnConvert() {
        MobileActions.tap(metricConversionsConversion.getTxt_input() );
        MobileActions.tap(metricConversionsConversion.getBtn_convert() );
    }

    /* Example mobile flows */
    @Step("Business Flow: Fill Form and Calculate Mortgage")
    public static void calculateMortgage(String amount, String term, String rate) {
        MobileActions.updateText(mortgageMain.txt_amount, amount);
        MobileActions.updateText(mortgageMain.txt_term, term);
        MobileActions.updateText(mortgageMain.txt_rate, rate);
        MobileActions.tap(mortgageMain.btn_calculate);
    }
}
