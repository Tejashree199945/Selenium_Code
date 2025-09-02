package Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;

import Base.TestBase;
import Utility.CommonActions;

public class Admin extends TestBase{ 




	

	public WebDriver driver;
	CommonActions commonActions;
	
	public Admin(WebDriver driver) {
		this.driver= driver;
		PageFactory.initElements(driver, this);
	}
}
