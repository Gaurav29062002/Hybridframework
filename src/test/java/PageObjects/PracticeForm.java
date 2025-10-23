package PageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class PracticeForm extends BasePage{

	public PracticeForm(WebDriver driver) {
		super(driver);
		// TODO Auto-generated constructor stub
	}
	
	@FindBy(xpath="//input[@id='reg_email']")
	WebElement email;
	
	@FindBy(xpath="//input[@id='reg_password']")
	WebElement password;
	
	@FindBy(xpath="//input[@name='register']")
	WebElement registerbtn;
	
	@FindBy(xpath="//div[@id='body']//p[2]")
	WebElement msgConfirmation;
	
	public void setemail(String regemail)
	{
		email.sendKeys(regemail);
	}
	
	public void setpassword(String pass)
	{
		password.sendKeys(pass);
	}
	
	public void clickregbtn()
	{
		registerbtn.click();
	}
	
	public String getConfirmationMsg() {
		try {
			return (msgConfirmation.getText());
		} catch(Exception e) {
			return (e.getMessage());
		}
	}

}
