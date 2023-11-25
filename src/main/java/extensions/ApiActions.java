package extensions;

import io.qameta.allure.Step;
import io.restassured.response.Response;
import utilities.CommonOps;

public class ApiActions extends CommonOps {

    @Step("Get Data From Server")
    public static Response get(String paramValues) {
        response = httpRequest.get(paramValues);
        response.prettyPrint();
        return response;
    }

    @Step("Extract Value From JSON Format")
    public static String extractFromJSON(Response response, String path) {
        jp = response.jsonPath();
        return jp.get(path).toString();
    }

}
