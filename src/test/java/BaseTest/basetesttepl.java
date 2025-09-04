package BaseTest;

import AdminPage.DashboardPage;
import AdminPage.MDM.ApprovalWorkFlow;
import AdminPage.MDM.Department;
import AdminPage.MDM.Plant;
import AdminPage.MDM.UserDetails;
import AdminPage.UpdateEmailPge;
import LoginHandling.LoginPage;
import Utils.PropertyReader;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

public class basetesttepl {

    protected LoginPage loginPage;
    protected DashboardPage dashboardPage;
    protected Department department;
    protected ApprovalWorkFlow approvalWorkFlow;
    protected Plant plant;
    protected UserDetails userDetails;
    protected UpdateEmailPge updateEmailPge;



    private static final ThreadLocal<WebDriver> driver = new ThreadLocal<WebDriver>();

    private WebDriver driver1;

    protected String brurl;

    @BeforeClass
    public void setup(){


        PropertyReader prreader= new PropertyReader();

        brurl = prreader.getprop("url");

         driver1= new ChromeDriver();

        driver1.get(brurl);
        driver1.manage().window().maximize();

        allpages();
    }


    @AfterClass
    public void teardown(){

        driver1.quit();
    }


    private void allpages(){

        loginPage = new LoginPage(driver1);
        dashboardPage=new DashboardPage(driver1);
        department=new Department(driver1);
        approvalWorkFlow= new ApprovalWorkFlow(driver1);
        plant = new Plant(driver1);
        userDetails = new UserDetails(driver1);
        updateEmailPge = new UpdateEmailPge(driver1);

    }

}
