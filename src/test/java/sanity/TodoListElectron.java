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

    @Test(description = "Test01 - Add And Verify New Task")
    @Description("This Test adds a new task and verifies it in the list of tasks")
    public void test01_addAndVerifyNewTask() {
        ElectronFlows.addNewTask("Learn Java");
        Verifications.verifyNumber(ElectronFlows.getNumberOfTasks(), 1);
    }

    @Test(description = "Test02 - Add And Verify New Tasks")
    @Description("This Test adds new tasks and verifies them the list of tasks")
    public void test02_addAndVerifyNewTasks() {
        ElectronFlows.addNewTask("Learn Java");
        ElectronFlows.addNewTask("Learn C#");
        ElectronFlows.addNewTask("Learn Python");
        Verifications.verifyNumber(ElectronFlows.getNumberOfTasks(), 3);
    }

    @Test(description = "Test03 - Add And Verify New Task's Color")
    @Description("This Test adds a new task and verifies its color values")
    public void test03_addAndVerifyNewTaskColor() {
        ElectronFlows.selectColorFromDropdown();
        ElectronFlows.addNewTask("Do homeworks");
        Verifications.verifyEqualValues(ElectronFlows.getColorParams(todoMain.color_in_todo.getAttribute("style").toString()), "rgb(114, 204, 87)");
    }

    @Test(description = "Test04 - Verify Today's Date On Opening")
    @Description("This Test verifies date is today on opening")
    public void test04_verifyDateIsToday() {
        Verifications.verifyEqualValues(todoMain.txt_date.getText(), LocalDate.now().toString());
    }

}
