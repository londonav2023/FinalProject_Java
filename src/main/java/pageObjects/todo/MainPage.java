package pageObjects.todo;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;

import java.util.List;

public class MainPage {

    @FindBy(how = How.CSS, using = "input[placeholder='Create a task']")
    public WebElement txt_create;

    @FindBy(how = How.CLASS_NAME, using = "view_2Ow90")
    public List<WebElement> list_tasks;

    @FindBy(how = How.CLASS_NAME, using = "destroy_19w1q")
    public WebElement btn_x;

    @FindBy(how = How.CLASS_NAME, using = "topWrapper_2caNE")
    public WebElement btn_colors;

    @FindBy(how = How.CLASS_NAME, using = "tag_21fhY")
    public WebElement colors_list;

    @FindBy(how = How.XPATH, using = "//span[@style= 'background: rgb(114, 204, 87);']")
    public WebElement btn_color_green;

    @FindBy(how = How.CLASS_NAME, using = "tag_3u4he")
    public WebElement color_in_todo;

    @FindBy(how = How.CLASS_NAME, using = "dateFormatted_3GjaR")
    public WebElement txt_date;
}
