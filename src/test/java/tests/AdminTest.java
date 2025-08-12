package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.AdminPage;
import pageObjects.LoginPage;
import testBase.BaseClass;

public class AdminTest extends BaseClass{
	
	LoginPage lp;
	AdminPage ap;
	
	@Test(priority=1)
	public void verifyMenuOptionCount_ClickAdmin()
	{
		lp = new LoginPage(driver);
		lp.Login("Admin", "admin123");
//		lp.setUsername("Admin");
//		lp.setPassword("admin123");
//		lp.clickLoginButton();
		
		ap = new AdminPage(driver);
		int totalMenuOptions = ap.getMenuCount();
		System.out.println("Total Options from Left side menu are " + totalMenuOptions);
		ap.clickAdmin();
		String expPage = ap.isAdminPageDisplayed();
		Assert.assertEquals(expPage, "Admin", "Test Failed");
		System.out.println("Test Passed");
	}
	
	@Test(priority=2)
	public void  verifySearchByUserName() throws InterruptedException
	{
//		lp = new LoginPage(driver);
//		lp.Login("Admin", "admin123");
		//Thread.sleep(3000);
		ap = new AdminPage(driver);
		ap.clickAdmin();
		Thread.sleep(3000);
		ap.searchByUsername("Admin");
		int resByUsername = ap.getResultCount();
		System.out.println("Total "+ resByUsername +" Record Found");
		driver.navigate().refresh();
		
	}
	
	@Test(priority=3)
	public void  verifySearchByUserRole() throws InterruptedException
	{
//		lp = new LoginPage(driver);
//		lp.Login("Admin", "admin123");
		//Thread.sleep(3000);
		ap = new AdminPage(driver);
		ap.clickAdmin();
		Thread.sleep(3000);
		ap.searchByUserRole();
		int resByUserRole = ap.getResultCount();
		System.out.println("Total "+ resByUserRole +" Records Found");
		driver.navigate().refresh();
		
	}
	
	@Test(priority=4)
	public void  verifySearchByUserStatus() throws InterruptedException
	{
//		lp = new LoginPage(driver);
//		lp.Login("Admin", "admin123");
		//Thread.sleep(3000);
		ap = new AdminPage(driver);
		ap.clickAdmin();
		Thread.sleep(3000);
		ap.searchByUserStatus();
		int resByUserStatus = ap.getResultCount();
		System.out.println("Total "+ resByUserStatus +" Records Found");
		driver.navigate().refresh();
		
	}

}
