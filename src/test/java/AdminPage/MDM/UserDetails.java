package AdminPage.MDM;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class UserDetails {

    WebDriver driver;

    public UserDetails(WebDriver driver){

        this.driver=driver;
        PageFactory.initElements(driver,this);

    }

    @FindBy(css="[fdprocessedid='a9p9vih']")
    private WebElement userdetails_Addbutton;

    @FindBy(css = "[class='ADLINEITEMADDBUTTON  float-end mb-1 me-2']")
    private WebElement userdetails_exportbutton;

    @FindBy(xpath = "(//*[@class='MuiSvgIcon-root MuiSvgIcon-fontSizeMedium DeleteIcon fs-5 css-vubbuv'])[7]")
    private WebElement userdetails_deleteoptionforseconduser;

    @FindBy(xpath = "(//*[@class='MuiSvgIcon-root MuiSvgIcon-fontSizeMedium EditIcon fs-5 css-vubbuv'])[7]")
    private WebElement userdetails_editseconduserbutton;


    // Add UserBox Elements

    @FindBy(name = "emailId")
    private WebElement userdetails_Inboxemaild;

    @FindBy(id = "userpassword")
    private WebElement userdetails_InBoxpasswordbutton;

    @FindBy(xpath = "(//*[@aria-label='Default select example'])[3]")
    private WebElement userdetails_InboxEmployeeId;

    @FindBy(xpath = "(//*[@aria-label='Default select example'])[4]")
    private WebElement userdetails_InboxFullName;

    @FindBy(xpath = "(//*[@aria-label='Default select example'])[5]")
    private WebElement userdetails_Inboxdesignation;

    @FindBy(xpath = "(//*[@class='form-select ADSELECT'])[1]")
    private WebElement userdetails_InboxRoles;

    @FindBy(xpath = "(//*[@class='form-select ADSELECT'])[2]")
    private WebElement userdetails_InboxPlant;

    @FindBy(xpath = "(//*[@class='form-select ADSELECT'])[2]")
    private WebElement userdetails_InboxDepartment;

    @FindBy(xpath = "(//*[@class='ADINPUTBTNCANCEL mt-4 me-2'])[2]")
    private WebElement userdetails_Inboxcancelbutton;

    @FindBy(xpath = "(//*[.='Add Item'])[2]")
    private WebElement userdetails_Additem;

/*
   Elements Ends Here
 */

    public WebElement getUserdetails_Addbutton() {
        return userdetails_Addbutton;
    }

    public WebElement getUserdetails_exportbutton() {
        return userdetails_exportbutton;
    }

    public WebElement getUserdetails_deleteoptionforseconduser() {
        return userdetails_deleteoptionforseconduser;
    }

    public WebElement getUserdetails_editseconduserbutton() {
        return userdetails_editseconduserbutton;
    }

    public WebElement getUserdetails_Inboxemaild() {
        return userdetails_Inboxemaild;
    }

    public WebElement getUserdetails_InBoxpasswordbutton() {
        return userdetails_InBoxpasswordbutton;
    }

    public WebElement getUserdetails_InboxEmployeeId() {
        return userdetails_InboxEmployeeId;
    }

    public WebElement getUserdetails_InboxFullName() {
        return userdetails_InboxFullName;
    }

    public WebElement getUserdetails_Inboxdesignation() {
        return userdetails_Inboxdesignation;
    }

    public WebElement getUserdetails_InboxRoles() {
        return userdetails_InboxRoles;
    }

    public WebElement getUserdetails_InboxPlant() {
        return userdetails_InboxPlant;
    }

    public WebElement getUserdetails_InboxDepartment() {
        return userdetails_InboxDepartment;
    }

    public WebElement getUserdetails_Inboxcancelbutton() {
        return userdetails_Inboxcancelbutton;
    }

    public WebElement getUserdetails_Additem() {
        return userdetails_Additem;
    }
}
