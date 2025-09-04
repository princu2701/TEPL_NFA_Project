package AdminPage.MDM;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Plant {

    WebDriver driver;

    public Plant (WebDriver driver){

        this.driver=driver;
        PageFactory.initElements(driver,this);

    }


    @FindBy(css = "[data-bs-target='#pills-plant']")
    private WebElement mdmplantbutton;

    @FindBy(xpath = "(//*[@class='ADLINEITEMADDBUTTON  float-end mb-1'])[2]")
    private WebElement mdmplantaddbutton;

    @FindBy(xpath = "[class='MuiSvgIcon-root MuiSvgIcon-fontSizeMedium EditIcon fs-5 css-vubbuv']")
    private WebElement mdmplantdeletebutton;

    @FindBy(xpath = "(//*[@class='MuiSvgIcon-root MuiSvgIcon-fontSizeMedium DeleteIcon fs-5 css-vubbuv'])[4]")
    private WebElement mdmplanteditbutton;

    public WebElement getMdmplantbutton() {
        return mdmplantbutton;
    }

    public WebElement getMdmplantaddbutton() {
        return mdmplantaddbutton;
    }

    public WebElement getMdmplantdeletebutton() {
        return mdmplantdeletebutton;
    }

    public WebElement getMdmplanteditbutton() {
        return mdmplanteditbutton;
    }



}
