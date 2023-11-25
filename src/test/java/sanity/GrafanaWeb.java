package sanity;

import extensions.UIActions;
import extensions.Verifications;
import io.qameta.allure.Description;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import utilities.CommonOps;
import workflows.WebFlows;

@Listeners(utilities.Listeners.class)
public class GrafanaWeb extends CommonOps {


    //Grafana tests
    @Test(description = "Test01 - Verify Header")
    @Description("This Test login verifies the main header")
    public void test01_verifyHeader() {
        WebFlows.login(getData("UserName"), getData("Password"));
        Verifications.verifyTextInElement(grafanaMain.head_Dashboard, "Home Dashboard");
    }

    @Test(description = "Test02 - Verify Default Users")
    @Description("This Test verifies the default users")
    public void test02_verifyDefaultUsers() {
        UIActions.mouseHover(grafanaLeftMenu.btn_server, grafanaServerAdmin.link_users);
        Verifications.numberOfElements(grafanaServerAdminMain.rows, 1);
    }

    @Test(description = "Test03 - Verify New User")
    @Description("This Test verifies a new user has been added")
    public void test03_verifyNewUser() {
        UIActions.mouseHover(grafanaLeftMenu.btn_server, grafanaServerAdmin.link_users);
        WebFlows.createNewUser("Aviad", "aviad.london@gmail.com", "londonav", "12345");
        Verifications.numberOfElements(grafanaServerAdminMain.rows, 2);
    }

    @Test(description = "Test04 - Verify New Deletion")
    @Description("This Test verifies the deletion of a user")
    public void test04_verifyUserDeletion() {
        UIActions.mouseHover(grafanaLeftMenu.btn_server, grafanaServerAdmin.link_users);
        WebFlows.deleteLastUser();
        Verifications.numberOfElements(grafanaServerAdminMain.rows, 1);
    }

    @Test(description = "Test05 - Verify Progress Steps")
    @Description("This Test verifies the default progress steps are displayed (using soft assertion)")
    public void test05_verifyProgressSteps() {
        Verifications.visibilityOfElements(grafanaMain.list_progressSteps);
    }

    @Test(description = "Test06 - Verify Avatar Icon")
    @Description("This Test verifies the Avatar Image Using Sikuli tool")
    public void test06_verifyAvatarIcon() {
        Verifications.visualElement("GrafanaAvatar");
    }

    @Test(description = "Test07 - Search Users", dataProvider = "data-provider-users", dataProviderClass = utilities.ManageDDT.class)
    @Description("This Test Searches Users in a table using DDT")
    public void test07_searchUsers(String user, String shouldExist) {
        UIActions.mouseHover(grafanaLeftMenu.btn_server, grafanaServerAdmin.link_users);
        WebFlows.searchAndVerifyUser(user, shouldExist);
    }


}
