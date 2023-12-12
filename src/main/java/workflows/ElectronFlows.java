package workflows;

import extensions.UIActions;
import io.qameta.allure.Step;
import org.openqa.selenium.Keys;
import utilities.CommonOps;

public class ElectronFlows extends CommonOps {
    /* Example Electron flows */
    @Step("Business Flow: Add New Task to the List")
    public static void addNewTask(String taskName) {
        UIActions.updateText(todoMain.getTxt_create(),taskName);
        UIActions.insertKey(todoMain.getTxt_create(), Keys.RETURN);
    }

    @Step("Business Flow:  Count and Return Number of Tasks in List")
    public static int getNumberOfTasks() {
        return todoMain.getList_tasks().size();
    }



    @Step("Business Flow: Empty Lists From Tasks")
    public static void emptyList() {
        for (int i = 0 ; i < getNumberOfTasks(); i++) {
            UIActions.mouseHover(todoMain.getBtn_x());
        }

    }

    /* My Electron flows */
    @Step("Business Flow: Click on color dropdown button")
    public static void selectColorFromDropdown() {
        UIActions.click(todoMain.getBtn_colors());
        UIActions.click(todoMain.getBtn_color_green());

    }

    @Step("Business Flow: Get Color Params")
    public static String getColorParams(String elem) {
        // Find the index of " : " and " ; "
        int colonIndex = elem.indexOf(":");
        int semicolonIndex = elem.indexOf(";");

        // Extract the substring between " : " and " ; "
        String extractedSubstring = elem.substring(colonIndex + 2, semicolonIndex).trim();
        return extractedSubstring;
    }


}
