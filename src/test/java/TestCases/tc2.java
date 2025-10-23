package TestCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import PageObjects.HomePage;
import PageObjects.Logintest;
import PageObjects.Myaccount;
import TestBase.BaseClass;

public class tc2 extends BaseClass{
	
	@Test(groups= {"Regression","Master"})
	public void verify_login()
	{
		try
		{
		//Homepage
		HomePage hp=new HomePage(driver);
		hp.clickaccount();
		
		
		//LoginPage
		Logintest lt=new Logintest(driver);
		lt.setusername(p.getProperty("email"));
		lt.setpassword(p.getProperty("password"));
		lt.clkbtn();
		
		//MyAccount
		Myaccount ma=new Myaccount(driver);
		boolean targetpage=ma.isMyAccountPageExists();
		Assert.assertTrue(targetpage);
		}
		catch(Exception e)
		{
			Assert.fail();
		}
	}

}
