package workflows;

import extensions.DBActions;
import extensions.UIActions;
import extensions.Verifications;
import io.qameta.allure.Step;
import org.openqa.selenium.Keys;
import utilities.CommonOps;

import java.util.List;

public class WebFlows extends CommonOps {
    /* My Web and DB Flows */
    @Step("Business Flow: Close Popup")
    public static void closePopup(){
        UIActions.switchToIFrame(myFitnessPalMain.popupIframe);
        UIActions.click(myFitnessPalMain.accept_button);
        UIActions.switchToMainContent();
    }

    @Step("Business Flow: Enter Search Value and Press Enter")
    public static void searchForValue(String searchValue){
        UIActions.click(myFitnessPalMain.search_field);
        UIActions.updateText(myFitnessPalMain.search_field, searchValue);
        UIActions.insertKey(myFitnessPalMain.search_field, Keys.ENTER);
    }

    @Step("Business Flow: Click on Desired Link")
    public static void clickOnLink() {
        UIActions.click(myFitnessPalMain.link_to_click);
    }

    @Step("Business Flow: Set Up Popup 'How Many Calories Did I Burn?'")
    public static void setupPopup(String weight, String howLong) {
        UIActions.click(myFitnessPalHowCaloriesPopup.weight_units_dropdown);
        UIActions.click(myFitnessPalHowCaloriesPopup.kilograms_option);
        UIActions.clearInputField(myFitnessPalHowCaloriesPopup.your_weight_field);
        UIActions.updateText(myFitnessPalHowCaloriesPopup.your_weight_field, weight);
        UIActions.updateText(myFitnessPalHowCaloriesPopup.how_long_field, howLong);
    }

    @Step("Business Flow: Login to Swag Labs")
    public static void loginSauce(String user, String pass) {
        UIActions.updateText(sauceDemoLogin.txt_username, user);
        UIActions.updateText(sauceDemoLogin.txt_password, pass);
        UIActions.click(sauceDemoLogin.btn_login);
    }

    @Step("Business Flow: Login to Swag Labs with DB Credentials")
    public static void loginSauceDB(String query) {
        List<String> cred = DBActions.getCredentials(query);
        UIActions.updateText(sauceDemoLogin.txt_username, cred.get(0));
        UIActions.updateText(sauceDemoLogin.txt_password, cred.get(1));
        UIActions.click(sauceDemoLogin.btn_login);
    }

    @Step("Business Flow: Get Single Result From DB")
    public static String loginDbReturnOneResult(String query) {
        String result = DBActions.getCredential(query);
        return result;
    }

    //Example Grafana Web and DB Flows
    @Step("Business Flow: Login to Grafana")
    public static void login(String user, String pass) {
        UIActions.updateText(grafanaLogin.txt_username, user);
        UIActions.updateText(grafanaLogin.txt_password, pass);
        UIActions.click(grafanaLogin.btn_login);
        UIActions.click(grafanaLogin.btn_skip);
    }

    @Step("Business Flow: Login to Grafana with DB Credentials")
    public static void loginDB() {
        String query = "SELECT name, password FROM Employees WHERE id = '3'";
        List<String> cred = DBActions.getCredentials(query);
        UIActions.updateText(grafanaLogin.txt_username, cred.get(0));
        UIActions.updateText(grafanaLogin.txt_password, cred.get(1));
        UIActions.click(grafanaLogin.btn_login);
        UIActions.click(grafanaLogin.btn_skip);
    }

    @Step("Business Flow: Create New User")
    public static void createNewUser(String name, String email, String userName, String pass) {
        UIActions.click(grafanaServerAdminMain.btn_newUser);
        UIActions.updateText(grafanaAddNewUser.txt_name, name);
        UIActions.updateText(grafanaAddNewUser.txt_email, email);
        UIActions.updateText(grafanaAddNewUser.txt_userName, userName);
        UIActions.updateText(grafanaAddNewUser.txt_password, pass);
        UIActions.click(grafanaAddNewUser.btn_create);
    }

    @Step("Business Flow: Delete Last User")
    public static void deleteLastUser(){
        UIActions.click(grafanaServerAdminMain.rows.get(grafanaServerAdminMain.rows.size()-1));
        UIActions.click(grafanaEditUser.btn_deleteUser);
        UIActions.click(grafanaEditUser.btn_confirmDeleteUser);
    }

    @Step("Business Flow: Search And Verify User")
    public static void searchAndVerifyUser(String user, String shouldExists) {
        UIActions.updateTextHuman(grafanaServerAdminMain.txt_search, user);
        if(shouldExists.equalsIgnoreCase("exists"))
            Verifications.existanceOfElement(grafanaServerAdminMain.rows);
        else if(shouldExists.equalsIgnoreCase("not-exist"))
            Verifications.nonExistanceOfElement(grafanaServerAdminMain.rows);
        else
            throw new RuntimeException(("Invalid Expected Output Option in Data Driven testing, Should be exists or not-exist"));
    }



}
