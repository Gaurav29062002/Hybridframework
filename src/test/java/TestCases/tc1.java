package TestCases;

import org.testng.annotations.Test;

import PageObjects.HomePage;
import PageObjects.PracticeForm;
import TestBase.BaseClass;

public class tc1 extends BaseClass{
	
	
	@Test(groups= {"Sanity", "Master"})
	public void register() throws InterruptedException
	{
		HomePage hp=new HomePage(driver);
		hp.clickaccount();
		
		
		PracticeForm pf=new PracticeForm(driver);
		pf.setemail(randomemail().toUpperCase()+"@gmail.com");
		pf.setpassword(randomALphaNumeric());
		pf.clickregbtn();
		Thread.sleep(15);
	}

}
