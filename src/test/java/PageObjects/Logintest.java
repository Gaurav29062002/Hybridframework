package PageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class Logintest extends BasePage{
	
	public Logintest(WebDriver driver) {
		super(driver);
		// TODO Auto-generated constructor stub
	}
	
	@FindBy(xpath= "//input[@id='username']")
	WebElement txtusername;
	
	@FindBy(xpath= "//input[@id='password']")
	WebElement txtpassword;
	
	@FindBy(xpath= "//input[@name='login']")
	WebElement btnsubmit;
	
	public void setusername(String email) {
		txtusername.sendKeys(email);
		
	}
	public void setpassword(String pass) {
		txtpassword.sendKeys(pass);
	}
	public void clkbtn() {
		btnsubmit.click();
	}
	
	
	

}
