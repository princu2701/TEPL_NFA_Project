package AdminPage;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.devtools.v137.page.Page;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class UpdateEmailPge {

    WebDriver driver;
    public UpdateEmailPge(WebDriver driver){

        this.driver=driver;

        PageFactory.initElements(driver,this);
    }

     @FindBy(css = "[class='form-select EmailSelectFIeld']")
    private WebElement emailtemplate_statusselect;

    @FindBy(css = "[class='form-control ADINPUT']")
    private WebElement emailtemplate_subjectentrybox;

    @FindBy(css = "[class='form-select EmailSelectFIeld INISUMMERNOTE']")
    private WebElement email_templatebodyselect;

    @FindBy(css = "[class='jodit-wysiwyg']")
    private WebElement email_bodyentrybox;

    @FindBy(css = "#button-addon1")
    private WebElement email_addemailbodytypebutton;

   @FindBy(css = "[class='EMAILUPDATEBUTTON']")
    private WebElement email_updatetemplatebutton;

   /*
       Element Part Ends Here
    */

    public WebElement getEmailtemplate_statusselect() {
        return emailtemplate_statusselect;
    }

    public WebElement getEmailtemplate_subjectentrybox() {
        return emailtemplate_subjectentrybox;
    }

    public WebElement getEmail_templatebodyselect() {
        return email_templatebodyselect;
    }

    public WebElement getEmail_bodyentrybox() {
        return email_bodyentrybox;
    }

    public WebElement getEmail_addemailbodytypebutton() {
        return email_addemailbodytypebutton;
    }

    public WebElement getEmail_updatetemplatebutton() {
        return email_updatetemplatebutton;
    }
}
