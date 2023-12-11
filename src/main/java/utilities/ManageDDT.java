package utilities;

import org.testng.annotations.DataProvider;

import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.util.List;


/* ///////ManageDDT Class: For functions to use CSV file as Data-Driven Tests /////////// */
public class ManageDDT extends CommonOps{

    @DataProvider(name = "data-provider-users")
    public Object[][] getDataObject() {
        return getDataFromCSV(getData("DDTFile"));
    }

    /* This function is used to read the CSV file */
    public static List<String> readCSV(String csvFile) {
        List<String> lines = null;
        File file = new File(csvFile);
        try {
            lines = Files.readAllLines(file.toPath(), StandardCharsets.UTF_8);
        } catch (IOException e) {
            e.printStackTrace();
        }
        return lines;
    }

    /* This function is used to retrieve data from CSV file  */
    public static Object[][] getDataFromCSV(String filePath) {
        Object[][] data = new Object[3][2];
        List<String> csvData = readCSV(filePath);
        for(int i = 0; i < csvData.size(); i++) {
            data[i][0] = csvData.get(i).split(",")[0];
            data[i][1] = csvData.get(i).split(",")[1];
        }
        return data;
    }
}
