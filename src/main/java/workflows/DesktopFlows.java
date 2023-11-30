package workflows;

import extensions.UIActions;
import io.qameta.allure.Step;
import utilities.CommonOps;

public class DesktopFlows extends CommonOps {

    @Step("Calculate Addition: 1 + 8")
    public static void calculateAddition() {
        UIActions.click(calcMain.btn_clear);
        UIActions.click(calcMain.btn_one);
        UIActions.click(calcMain.btn_plus);
        UIActions.click(calcMain.btn_eight);
        UIActions.click(calcMain.btn_equals);

    }

    @Step("Calculate Addition: 7 - 5")
    public static void calculateSubtraction() {
        UIActions.click(calcMain.btn_clear);
        UIActions.click(calcMain.btn_seven);
        UIActions.click(calcMain.btn_minus);
        UIActions.click(calcMain.btn_five);
        UIActions.click(calcMain.btn_equals);
    }

    @Step("Calculate Multiply By: 6 * 9")
    public static void calculateMultiplyBy() {
        UIActions.click(calcMain.btn_clear);
        UIActions.click(calcMain.btn_six);
        UIActions.click(calcMain.btn_multiply_by);
        UIActions.click(calcMain.btn_nine);
        UIActions.click(calcMain.btn_equals);
    }

    @Step("Calculate Divide By: 8 / 2")
    public static void calculateDivideBy() {
        UIActions.click(calcMain.btn_clear);
        UIActions.click(calcMain.btn_eight);
        UIActions.click(calcMain.btn_divide_by);
        UIActions.click(calcMain.btn_two);
        UIActions.click(calcMain.btn_equals);
    }

}
