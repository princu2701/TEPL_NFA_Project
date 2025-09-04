package AdminPage;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class DelegationPage {

    WebDriver driver;
    public DelegationPage(WebDriver driver){

        this.driver=driver;
        PageFactory.initElements(driver,this);
    }

    @FindBy(xpath = "(//*[@class='form-select ADINPUT'])[1]")
    private WebElement delegation_fromuserselectbutton;

    @FindBy(xpath = "(//*[@class='form-select ADINPUT'])[2]")
    private WebElement delegation_touserselectbutton;

//    @FindBy(xpath = "")
}
