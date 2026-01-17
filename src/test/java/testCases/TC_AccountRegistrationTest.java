package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.AccountRegistrationPage;
import pageObjects.homePage;
import testBase.Basetest;

public class TC_AccountRegistrationTest extends Basetest{
	
	
	@Test
	public void verify_account_registration(){
		logger.info("SSSSTTAARRTTTIINNGG");
		try
		{
		homePage hp=new homePage(driver);
		hp.clickMyAccount();
		logger.info("clicked on myaccount lnk");
		hp.clickRegister();
		logger.info("clicked on register lnk");
		
		AccountRegistrationPage regpage = new AccountRegistrationPage(driver);
		
		logger.info("Providing custome details");
		regpage.setFirstName(randomeString().toUpperCase());
		regpage.setLastName(randomeString().toUpperCase());
		regpage.setEmail(randomeString()+"@gmail.com");
		regpage.settelephone(randomenumberic());
		
		String password = randomAplhaNumeric();
		regpage.setpassword(password);
		regpage.setConfirmPassword(password);
		
		regpage.setPrivacyPolicy();
		regpage.clickContinue();
		logger.info("validating expected mssg");
		String confmsg=regpage.getConfirmationMsg();
		Assert.assertEquals(confmsg,"Your Account Has Been Created!");
		}
		catch(Exception e) {
			logger.error("Exception");
			logger.debug("Debug logs...");
			Assert.assertTrue(false);
		}
		logger.info("FFFIIINNNIISSSHHHEEDDD");
	}
}
