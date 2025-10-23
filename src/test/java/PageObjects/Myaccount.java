package PageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class Myaccount extends BasePage{

	public Myaccount(WebDriver driver) {
		super(driver);
		// TODO Auto-generated constructor stub
	}
	
	@FindBy(xpath= "//a[normalize-space()='Dashboard']")
	WebElement heading;
	
	public boolean isMyAccountPageExists() {
		try
		{
			return (heading.isDisplayed());
		}
		catch(Exception e)
		{
			return false;
		}
	}

}
