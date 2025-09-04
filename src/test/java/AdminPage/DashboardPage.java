package AdminPage;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class DashboardPage {

    WebDriver driver;
    public DashboardPage(WebDriver driver){

        this.driver= driver;
        PageFactory.initElements(driver,this);

    }


    @FindBy(partialLinkText = "Dash")
    private WebElement dashboardbutton;

    @FindBy(xpath = "//*[.='PENDING']")
    private WebElement pendingnfabutton;

    @FindBy(xpath = "//*[.='COMPLETED']")
    private WebElement completednfabutton;

    @FindBy(xpath = "//*[.='IN PROGRESS']")
    private WebElement inprogessnfabutton;

    @FindBy(xpath = "//*[.='REJECTED']")
    private WebElement rejectednfabutton;

    @FindBy(css = "[class='fs-4 mt-2']")
    private WebElement logoutbutton;

   @FindBy(xpath = "//*[.='MDM']")
    private WebElement MDMbutton;

   @FindBy(linkText = "Update Email Template")
    private WebElement updateEmilButton;

   @FindBy(linkText = "Delegation")
    private WebElement delegationbutton;

   @FindBy(css = "[class='btn border-0 dashboard-dropdown-btn']")
    private WebElement latestnfaviewbutton;

    public WebElement getDashboardbutton() {
        return dashboardbutton;
    }

    public WebElement getPendingnfabutton() {
        return pendingnfabutton;
    }

    public WebElement getCompletednfabutton() {
        return completednfabutton;
    }

    public WebElement getInprogessnfabutton() {
        return inprogessnfabutton;
    }

    public WebElement getRejectednfabutton() {
        return rejectednfabutton;
    }

    public WebElement getLogoutbutton() {
        return logoutbutton;
    }

    public WebElement getMDMbutton() {
        return MDMbutton;
    }

    public WebElement getUpdateEmilButton() {
        return updateEmilButton;
    }

    public WebElement getDelegationbutton() {
        return delegationbutton;
    }

    public WebElement getLatestnfaviewbutton() {
        return latestnfaviewbutton;
    }
}
