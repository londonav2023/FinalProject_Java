package workflows;

import extensions.UIActions;
import io.qameta.allure.Step;
import utilities.CommonOps;

public class DesktopFlows extends CommonOps {

    /* My Desktop flows */
    @Step("Business Flow: Calculate Addition: 1 + 8")
    public static void calculateAddition() {
        UIActions.click(calcMain.getBtn_clear());
        UIActions.click(calcMain.getBtn_one());
        UIActions.click(calcMain.getBtn_plus());
        UIActions.click(calcMain.getBtn_eight());
        UIActions.click(calcMain.getBtn_equals());

    }

    @Step("Business Flow: Calculate Addition: 7 - 5")
    public static void calculateSubtraction() {
        UIActions.click(calcMain.getBtn_clear());
        UIActions.click(calcMain.getBtn_seven());
        UIActions.click(calcMain.getBtn_minus());
        UIActions.click(calcMain.getBtn_five());
        UIActions.click(calcMain.getBtn_equals());
    }

    @Step("Business Flow: Calculate Multiply By: 6 * 9")
    public static void calculateMultiplyBy() {
        UIActions.click(calcMain.getBtn_clear());
        UIActions.click(calcMain.getBtn_six());
        UIActions.click(calcMain.getBtn_multiply_by());
        UIActions.click(calcMain.getBtn_nine());
        UIActions.click(calcMain.getBtn_equals());
    }

    @Step("Business Flow: Calculate Divide By: 8 / 2")
    public static void calculateDivideBy() {
        UIActions.click(calcMain.getBtn_clear());
        UIActions.click(calcMain.getBtn_eight());
        UIActions.click(calcMain.getBtn_divide_by());
        UIActions.click(calcMain.getBtn_two());
        UIActions.click(calcMain.getBtn_equals());
    }

}
