package AllTestClasses;

import BaseTest.basetesttepl;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class AdminTestClass1 extends basetesttepl {

    @Test(dataProvider = "invalidLoginData")
    public void invalidlogin(String username, String password) throws InterruptedException {

          loginPage.login(username, password);
          Thread.sleep(500);
        System.out.println("Username: "+ username + "Password: "+ password);

      }


      @Test
      public void login(){

        //Login will be done with assertion
        loginPage.adminvalidlogin();



      }




    @DataProvider(name = "invalidLoginData")
    public Object[][] invalidLoginData() {
        return new Object[][] {
                // Empty input
                {"", ""},
                {"", "ValidPass123"},
                {"validUser", ""},

                // Invalid usernames
                {"wrongUser", "ValidPass123"},
                {"user@#123", "ValidPass123"},
                {" user1 ", "ValidPass123"},
                {"' OR 1=1--", "ValidPass123"},   // SQL Injection
                {"<script>alert(1)</script>", "ValidPass123"}, // XSS
                {"a", "ValidPass123"},            // too short username
                {"longusername_longusername_longusername_longusername", "ValidPass123"},
                // Invalid passwords
                {"validUser", "wrongPass"},
                {"validUser", "pass word"},
                {"validUser", "@@@@@@"},
                {"validUser", "12"},
                {"validUser", "veryveryveryveryverylongpassword123456789"},
                // Case sensitivity checks
                {"VALIDUSER", "ValidPass123"},
                {"validUser", "VALIDPASS123"},
                {"ValidUser", "validpass123"},

        };

      }


}
