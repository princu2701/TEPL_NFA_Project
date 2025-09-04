package AdminPage.MDM;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.util.List;

public class Department {

    WebDriver driver;

    public Department(WebDriver driver){

        this.driver= driver;
        PageFactory.initElements(driver,this);

    }

    @FindBy(css = "#pills-department-tab")
    private WebElement mdmdepartmentbutton;

    @FindBy(css = "[class='ADLINEITEMADDBUTTON  float-end mb-1']")
    private WebElement mdmdeparmentaddbutton;

    @FindBy(xpath = "(//*[@class='MuiSvgIcon-root MuiSvgIcon-fontSizeMedium DeleteIcon fs-5 css-vubbuv'])")
    private List <WebElement> mdmdepartmentdeletebutton;

    @FindBy(xpath = "(//*[@class=''MuiSvgIcon-root MuiSvgIcon-fontSizeMedium EditIcon fs-5 css-vubbuv'])")
    private List <WebElement> mdmdepartmenteditbutton;


    public WebElement getMdmdepartmentbutton() {
        return mdmdepartmentbutton;
    }

    public WebElement getMdmdeparmentaddbutton() {
        return mdmdeparmentaddbutton;
    }

    public List<WebElement> getMdmdepartmentdeletebutton() {
        return mdmdepartmentdeletebutton;
    }

    public List<WebElement> getMdmdepartmenteditbutton() {
        return mdmdepartmenteditbutton;
    }
}
