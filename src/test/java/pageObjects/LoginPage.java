package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LoginPage extends BasePage{
	
	public LoginPage(WebDriver driver)
	{
		super(driver);
	}
	
	@FindBy(xpath="//input[@placeholder='Username']")
	WebElement txtUsername;
	@FindBy(xpath="//input[@placeholder='Password']")
	WebElement txtPassword;
	@FindBy(xpath="//button[normalize-space()='Login']")
	WebElement btnLogin;
	@FindBy(xpath="//h6[normalize-space()='Dashboard']")
	WebElement txtDashbaord;
	
	
//	public void setUsername(String name)
//	{
//		txtUsername.sendKeys(name);
//	}
//	public void setPassword(String password)
//	{
//		txtPassword.sendKeys(password);
//		
//	}
//	
//	public void clickLoginButton()
//	{
//		btnLogin.click(); 
//	}
	
	
	
	public void Login(String name, String pwd)
	{
		txtUsername.sendKeys(name);
		txtPassword.sendKeys(pwd);
		btnLogin.click();
	}
	public String checkDashboardIsPresent()
	{
		try 
		{
			return (txtDashbaord.getText());
		}
		catch(Exception e) 
		{
			return (e.getMessage());
		}
	}
	

}
