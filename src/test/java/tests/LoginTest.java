package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.LoginPage;
import testBase.BaseClass;

public class LoginTest extends BaseClass
{
	
	@Test
	public void verfiyLoginTest()
	{
		try 
		{
			LoginPage lp = new LoginPage(driver);
			lp.Login("Admin", "admin123");
//			lp.setUsername("Admin");
//			lp.setPassword("admin123");
//			lp.clickLoginButton();
			
		    String res = lp.checkDashboardIsPresent();
		    Assert.assertEquals(res, "Dashboard");
			System.out.println("Test Passed");
		}
		catch(Exception e)
		{
			System.out.println(e.getMessage());
		}
	}
	

}
