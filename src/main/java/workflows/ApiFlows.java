package workflows;

import extensions.ApiActions;
import io.qameta.allure.Step;
import utilities.CommonOps;

public class ApiFlows extends CommonOps {

    /* My API flows */
    @Step("Business Flow: Get Users List From Reqres")
    public static String getListUsers(String jPath) {
        response = ApiActions.get("/api/users");
        return ApiActions.extractFromJSON(response, jPath);
    }

    @Step("Business Flow: Insert User to Reqres")
    public static void postUser(String name, String job) {
        params.put("name", name);
        params.put("job", job);
        ApiActions.post(params, "/api/users");
    }

    @Step("Business Flow: Update Existing User in Reqres")
    public static void updateUser(String name, String job, String id) {
        params.put("name", name);
        params.put("job", job);
        ApiActions.put(params, "/api/users/" + id);
    }

    @Step("Business Flow: Delete Existing User in Reqres")
    public static void deleteUser(String id) {
        ApiActions.delete(id);
    }



    /* Grafana API flows */
    @Step("Business Flow: Get Team Property")
    public static String getTeamProperty(String jPath) {
        response = ApiActions.get("/api/teams/search");
        return ApiActions.extractFromJSON(response, jPath);
    }

    @Step("Business Flow: Create New Team in Grafana")
    public static void postTeam(String name, String email) {
        params.put("name", name);
        params.put("email", email);
        ApiActions.post(params, "/api/teams");
    }

    @Step("Business Flow: Update Existing Team in Grafana")
    public static void updateTeam(String name, String email, String id) {
        params.put("name", name);
        params.put("email", email);
        ApiActions.put(params, "/api/teams/" + id);
    }

    @Step("Business Flow: Delete Existing Team in Grafana")
    public static void deleteTeam(String id) {
        ApiActions.delete(id);
    }

}
