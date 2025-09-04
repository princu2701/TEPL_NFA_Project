package AdminPage.MDM;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.devtools.v137.page.Page;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ApprovalWorkFlow {

    WebDriver driver;
    public ApprovalWorkFlow(WebDriver driver){

        this.driver=driver;
        PageFactory.initElements(driver,this);

    }

    @FindBy(xpath = "(//*[.=' Add'])[6]")
    private WebElement approvalworkflow_addbutton;

    @FindBy(xpath = "(//*[@class='form-select ADSELECT '])[1]")
    private WebElement approvalwork_deparmtentselectinbox;

    @FindBy(xpath = "(//*[@class='form-select ADSELECT '])[2]")
    private WebElement approvalwork_initiatorselectinbox;

    @FindBy(css = "[class='form-select ADSELECT']")
    private WebElement approvalwork_userselectinbox;

    @FindBy(xpath = "(//*[@class='ADINPUTBTNCANCEL mt-4 me-2'])[2]")
    private WebElement approvalwork_cancelbuttoninbox;

    @FindBy(xpath = "(//*[@class='ADINPUTBUTTON mt-4'])[2]")
    private WebElement approvalwork_additeminboxbutton;

    public WebElement getApprovalwork_deparmtentselectinbox() {
        return approvalwork_deparmtentselectinbox;
    }

    public WebElement getApprovalwork_initiatorselectinbox() {
        return approvalwork_initiatorselectinbox;
    }

    public WebElement getApprovalwork_userselectinbox() {
        return approvalwork_userselectinbox;
    }

    public WebElement getApprovalwork_cancelbuttoninbox() {
        return approvalwork_cancelbuttoninbox;
    }

    public WebElement getApprovalwork_additeminboxbutton() {
        return approvalwork_additeminboxbutton;
    }




}
