package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.homePage;
import pageObjects.MyAccountPage;
import pageObjects.LoginPage;
import testBase.Basetest;
import utilities.DataProviders;

public class TC003_LoginDDT extends Basetest {

    @Test(dataProvider = "LoginData", dataProviderClass = DataProviders.class,groups="Datadriven")
    public void Verify_LoginDDT(String email, String pwd, String exp) {

        logger.info("Starting TC003_LoginDDT--");

        // Home Page
        homePage hp = new homePage(driver);
        hp.clickMyAccount();
        hp.clciklogin();

        // Login Page
        LoginPage lp = new LoginPage(driver);
        lp.setemail(email);
        lp.setpassword(pwd);
        lp.clicklogin();

        // My Account
        MyAccountPage macc = new MyAccountPage(driver);
        boolean visible = macc.isMyAccountExists();

        /*
         Data is valid   - login success - test pass - logout
                           login failed  - test fail

         Data is invalid - login success - test fail - logout
                           login failed  - test pass
        */

        if (exp.equalsIgnoreCase("Valid")) {
            if (visible) {
                try { macc.clicklogout(); } catch (Exception e) {}
                Assert.assertTrue(true);
            } else {
                Assert.assertTrue(false);
            }
        }
        else if (exp.equalsIgnoreCase("Invalid")) {
            if (visible) {
                try { macc.clicklogout(); } catch (Exception e) {}
                Assert.assertTrue(false);
            } else {
                Assert.assertTrue(true);
            }
        }

        logger.info("TC003_LoginDDT Test Finished--");
    }
}