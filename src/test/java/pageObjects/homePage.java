package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class homePage extends BasePage{
	
	public homePage(WebDriver driver) {
		super(driver);
	}

@FindBy(xpath="//span[normalize-space()='My Account']")
WebElement lnkMyAccount;

@FindBy(xpath="//a[normalize-space()='Register']")
WebElement lnkregister;

@FindBy(xpath="//ul[@class='dropdown-menu dropdown-menu-right']//a[normalize-space()='Login']")
WebElement lnklogin;



public void clickRegister() {
	
	lnkregister.click();
}
public void clickMyAccount() {
	lnkMyAccount.click();
}
public void clciklogin() {
	lnklogin.click();
}


}
