package extensions;

import io.qameta.allure.Step;
import utilities.CommonOps;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class DBActions extends CommonOps {

    @Step("Get Results from Database")
    public static List<String> getCredentials(String query) {
        List<String> credentials = new ArrayList<String>();
        try {
            rs = stmt.executeQuery(query);
            rs.next();
            credentials.add(rs.getString(1));
            credentials.add(rs.getString(2));
        } catch (Exception e) {
            System.out.println("Error Occurred while Printing Table Data, See Details: " + e);
        }
        return credentials;
    }

    @Step("Get One Result from Database")
    public static String getCredential(String query) {
        String credential = new String();
        try {
            rs = stmt.executeQuery(query);
            rs.next();
            credential = rs.getString(1);
        } catch (Exception e) {
            System.out.println("Error Occurred while Printing Table Data, See Details: " + e);
        }
        return credential;
    }



}
