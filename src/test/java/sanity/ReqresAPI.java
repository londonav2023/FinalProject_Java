package sanity;

import extensions.Verifications;
import io.qameta.allure.Description;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import utilities.CommonOps;
import workflows.ApiFlows;

@Listeners(utilities.Listeners.class)
public class ReqresAPI extends CommonOps {

    // Test to verify if a user exists in the response
    @Test(description = "Test 01: Get Users From Reqres And Verify User")
    @Description("This Test Verifies User Property exists")
    public void test01_verifyUserExists() {
        Verifications.verifyText(ApiFlows.getListUsers("data[0].first_name"), "George");
    }

    // Test to get users list from Reqres and verify if the request succeeded
    @Test(description = "Test 02: Get Users From Reqres")
    @Description("This Test Gets Users List From Reqres and Verify If Succeeded")
    public void test02_GetUsersAndVerify() {
        ApiFlows.getListUsers("data[0].first_name");
        Verifications.verifyNumber(response.getStatusCode(), 200);
    }

    // Test to add a user to Reqres and verify if the request succeeded
    @Test(description = "Test 03: Add User And Verify If Succeeded")
    @Description("This Test Adds a User to Reqres and Verify If Succeeded")
    public void test03_addTeamAndVerify() {
        ApiFlows.postUser("Aviad", "qa");
        Verifications.verifyNumber(response.getStatusCode(), 201);
    }

    // Test to update a user in Reqres and verify if the request succeeded
    @Test(description = "Test 04: Update User And Verify If Succeeded")
    @Description("This Test Updates a User in Reqres and Verify if succeeded")
    public void test04_updateUserAndVerify() {
        String id = ApiFlows.getListUsers("data[2].id");
        ApiFlows.updateUser("Aviad", "QA Engineer", id);
        Verifications.verifyNumber(response.getStatusCode(), 200);
    }

    // Test to delete a user from Reqres and verify if the request succeeded
    @Test(description = "Test 05: Delete Team And Verify")
    @Description("This Test Deletes a Team to Grafana and Verify it")
    public void test05_deleteTeamAndVerify() {
        String id = ApiFlows.getListUsers("data[2].id");
        ApiFlows.deleteUser(id);
        Verifications.verifyNumber(response.getStatusCode(), 204);
    }

}
