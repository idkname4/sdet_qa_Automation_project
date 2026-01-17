package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;

public class BasePage {

	// TODO Auto-generated method stub
	WebDriver driver;
	public BasePage (WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	
	}

}
