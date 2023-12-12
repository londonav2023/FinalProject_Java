package sanity;

import extensions.Verifications;
import io.qameta.allure.Description;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import utilities.CommonOps;
import workflows.ElectronFlows;

import java.time.LocalDate;

@Listeners(utilities.Listeners.class)
public class TodoListElectron extends CommonOps {

    // Test to add a new task and verify it in the list of tasks
    @Test(description = "Test01 - Add And Verify New Task")
    @Description("This Test adds a new task and verifies it in the list of tasks")
    public void test01_addAndVerifyNewTask() {
        ElectronFlows.addNewTask("Learn Java");
        Verifications.verifyNumber(ElectronFlows.getNumberOfTasks(), 1);
    }

    // Test to add multiple new tasks and verify them in the list of tasks
    @Test(description = "Test02 - Add And Verify New Tasks")
    @Description("This Test adds new tasks and verifies them the list of tasks")
    public void test02_addAndVerifyNewTasks() {
        ElectronFlows.addNewTask("Learn Java");
        ElectronFlows.addNewTask("Learn C#");
        ElectronFlows.addNewTask("Learn Python");
        Verifications.verifyNumber(ElectronFlows.getNumberOfTasks(), 3);
    }

    // Test to add a new task and verify its color values
    @Test(description = "Test03 - Add And Verify New Task's Color")
    @Description("This Test adds a new task and verifies its color values")
    public void test03_addAndVerifyNewTaskColor() {
        ElectronFlows.selectColorFromDropdown();
        ElectronFlows.addNewTask("Do homeworks");
        Verifications.verifyEqualValues(ElectronFlows.getColorParams(todoMain.getColor_in_todo().getAttribute("style").toString()), "rgb(114, 204, 87)");
    }

    // Test to verify if the date shown is today's date on opening
    @Test(description = "Test04 - Verify Today's Date On Opening")
    @Description("This Test verifies date is today on opening")
    public void test04_verifyDateIsToday() {
        Verifications.verifyEqualValues(todoMain.getTxt_date().getText(), LocalDate.now().toString());
    }
}
