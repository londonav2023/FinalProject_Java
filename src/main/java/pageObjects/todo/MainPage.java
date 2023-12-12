package pageObjects.todo;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;

import java.util.List;

public class MainPage {

    @FindBy(how = How.CSS, using = "input[placeholder='Create a task']")
    private WebElement txt_create;

    @FindBy(how = How.CLASS_NAME, using = "view_2Ow90")
    private List<WebElement> list_tasks;

    @FindBy(how = How.CLASS_NAME, using = "destroy_19w1q")
    private WebElement btn_x;

    @FindBy(how = How.CLASS_NAME, using = "topWrapper_2caNE")
    private WebElement btn_colors;

    @FindBy(how = How.CLASS_NAME, using = "tag_21fhY")
    private WebElement colors_list;

    @FindBy(how = How.XPATH, using = "//span[@style= 'background: rgb(114, 204, 87);']")
    private WebElement btn_color_green;

    @FindBy(how = How.CLASS_NAME, using = "tag_3u4he")
    private WebElement color_in_todo;

    @FindBy(how = How.CLASS_NAME, using = "dateFormatted_3GjaR")
    private WebElement txt_date;

    public WebElement getTxt_create(){
        return txt_create;
    }

    public List<WebElement> getList_tasks(){
        return list_tasks;
    }

    public WebElement getBtn_x(){
        return btn_x;
    }

    public WebElement getBtn_colors(){
        return btn_colors;
    }

    public WebElement getColors_list(){
        return colors_list;
    }

    public WebElement getBtn_color_green(){
        return btn_color_green;
    }

    public WebElement getColor_in_todo(){
        return color_in_todo;
    }

    public WebElement getTxt_date(){
        return txt_date;
    }
}
