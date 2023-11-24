package workflows;

import extensions.UIActions;
import extensions.Verifications;
import io.qameta.allure.Step;
import utilities.CommonOps;

public class WebFlows extends CommonOps {
    @Step("Business Flow: Close Popup")
    public static void closePopup(){
        UIActions.switchToIFrame(myFitnessPalMain.popupIframe);
        UIActions.click(myFitnessPalMain.accept_button);
        UIActions.switchToMainContent();
    }

    @Step("Business Flow: Enter Search Value and Press Enter")
    public static void searchForValue(String searchValue){
        UIActions.click(myFitnessPalMain.search_field);
        UIActions.updateTextAndEnter(myFitnessPalMain.search_field, searchValue);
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



    //Grafana Flows
    @Step("Business Flow: Get Header Title")
    public static String getHeaderTitle() {
        return UIActions.getElementText(myFitnessPalMain.header);
    }



    @Step("Business Flow: Login")
    public static void login(String user, String pass) {
        UIActions.updateText(grafanaLogin.txt_username, user);
        UIActions.updateText(grafanaLogin.txt_password, pass);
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
