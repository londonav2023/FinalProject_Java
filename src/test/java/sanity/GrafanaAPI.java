package sanity;

import extensions.Verifications;
import io.qameta.allure.Description;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import utilities.CommonOps;
import workflows.ApiFlows;

@Listeners(utilities.Listeners.class)
public class GrafanaAPI extends CommonOps {

    @Test(description = "Test 01: Get Team From Grafana")
    @Description("This Test Verify Team Property")
    public void test01_verifyTeam() {
        Verifications.verifyText(ApiFlows.getTeamProperty("teams[1].name"), "Kuku");
    }

    @Test(description = "Test 02: Add Team And Verify")
    @Description("This Test Adds a Team to Grafana and Verify it")
    public void test02_addTeamAndVerify() {
        ApiFlows.postTeam("AviadTeam", "aviad@team.com");
        Verifications.verifyText(ApiFlows.getTeamProperty("teams[0].name"), "AviadTeam");
    }

    @Test(description = "Test 03: Update Team And Verify")
    @Description("This Test Updates a Team to Grafana and Verify it")
    public void test03_updateTeamAndVerify() {
        String id = ApiFlows.getTeamProperty("teams[0].id");
        ApiFlows.updateTeam("AviadTeam", "aviadl.work@gmail.com", id);
        Verifications.verifyText(ApiFlows.getTeamProperty("teams[0].email"), "aviadl.work@gmail.com");
    }

    @Test(description = "Test 04: Delete Team And Verify")
    @Description("This Test Deletes a Team to Grafana and Verify it")
    public void test04_deleteTeamAndVerify() {
        //Verifications.verifyText(ApiFlows.getTeamProperty("totalCount"), "2");
        String id = ApiFlows.getTeamProperty("teams[0].id");
        ApiFlows.deleteTeam(id);
        Verifications.verifyText(ApiFlows.getTeamProperty("totalCount"), "1");
    }

}
