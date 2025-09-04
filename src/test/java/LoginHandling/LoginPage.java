package LoginHandling;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import javax.swing.*;
import java.io.FileInputStream;
import java.time.Duration;

public class LoginPage {
    WebDriver driver;
    public LoginPage(WebDriver driver){

        this.driver=driver;
        PageFactory.initElements(driver, this);
    }

    @FindBy(css = "[placeholder='username']")
    private WebElement loginusename;

    @FindBy(css = "[placeholder='Enter your password']")
    private WebElement loginpassword;

    @FindBy(css = "[class='btn btn-primary']")
    private WebElement loginbutton;

    public WebElement getLoginusename() {
        return loginusename;
    }

    public WebElement getLoginpassword() {
        return loginpassword;
    }

    public WebElement getLoginbutton() {
        return loginbutton;
    }

    public void login(String username, String password) throws InterruptedException {

        loginusename.sendKeys(username);
        loginpassword.sendKeys(password);
        loginbutton.click();
        loginusename.sendKeys(Keys.CONTROL + "a");
        loginusename.sendKeys(Keys.DELETE);
        loginpassword.sendKeys(Keys.CONTROL + "a");
        loginpassword.sendKeys(Keys.DELETE);
        Thread.sleep(800);

    }

    public void adminvalidlogin(){

        try{

            FileInputStream fileInputStream = new FileInputStream("C:\\Users\\Prince\\Desktop\\NFAUser.xlsx");
            Workbook workbook=WorkbookFactory.create(fileInputStream);
            Sheet sheet=workbook.getSheet("Sheet1");
            String username= sheet.getRow(1).getCell(0).getStringCellValue();
            String password= sheet.getRow(1).getCell(1).getStringCellValue();
            loginusename.sendKeys(username);
            loginpassword.sendKeys(password);
            loginbutton.click();
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            wait.until(ExpectedConditions.urlToBe("http://10.75.16.113:8011/#/dashboard"));

        }catch (Exception e){

            System.out.println("Exception e: "+ e.getMessage());
            e.printStackTrace();
        }

    }




}
