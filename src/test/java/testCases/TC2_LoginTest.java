package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.LoginPage;
import pageObjects.MyAccountPage;
import pageObjects.homePage;
import testBase.Basetest;

public class TC2_LoginTest extends Basetest {
	
	@Test
	public void verify_login() {
		logger.info("SSSSSTTTAARTTTIIING TTHHEE LOOOGGIN PPAAGE ");
		try
		{
		homePage hp = new homePage(driver);
		hp.clickMyAccount();
		hp.clciklogin();
		
		LoginPage lp =new LoginPage(driver);
		lp.setemail(p.getProperty("email"));
		lp.setpassword(p.getProperty("password"));
		lp.clicklogin();
		
		MyAccountPage macc = new MyAccountPage(driver);
		boolean targetisthere=macc.isMyAccountExists();
		
		Assert.assertTrue(targetisthere);
		}
		catch(Exception e) {
			Assert.assertTrue(false);
		}
		logger.info("finisshhhhhhhhed");
	}

}
