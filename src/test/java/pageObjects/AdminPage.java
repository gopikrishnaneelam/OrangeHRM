package pageObjects;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class AdminPage extends BasePage{
	
	public AdminPage(WebDriver driver)
	{
		super(driver);
	}
	
	@FindBy(xpath="//ul[@class='oxd-main-menu']//li")
	List<WebElement> menuOptions;
	@FindBy(xpath="//ul[@class='oxd-main-menu']//li[1]")
	WebElement lnkAdmin;
	@FindBy(xpath="//h6[normalize-space()='Admin']")
	WebElement txtAdmin;
	
	@FindBy(xpath="//label[normalize-space()='Username']/following::input[1]")
	WebElement txtUsername;
	@FindBy(xpath="//button[@type='submit']")
	WebElement btnSearch;
	
	@FindBy(xpath="//div[@class='oxd-table-card']")
	List<WebElement> totalRows;
	
	@FindBy(xpath="//label[text()='User Role']/following::div[1]")
	WebElement drpUserRole;
	@FindBy(xpath="//div[@role='listbox']//div[2]")
	WebElement adminOpt;
	
	@FindBy(xpath="//label[text()='Status']/following::div[1]")
	WebElement drpStatus;
	@FindBy(xpath="//div[@role='listbox']//div[2]")
	WebElement enableOpt;
	
	
	
	
	public int getMenuCount()
	{
		return menuOptions.size();
	}
	
	public void clickAdmin()
	{
		lnkAdmin.click();
	}
	
	public String isAdminPageDisplayed()
	{
		try
		{
			return txtAdmin.getText();
		}
		catch(Exception e)
		{
			return (e.getMessage());
		}
	}
	
	public void searchByUsername(String name) {
		txtUsername.sendKeys(name);
		btnSearch.click();
    }
	
	public void searchByUserRole() {
		drpUserRole.click();
		adminOpt.click();
		btnSearch.click();
    }
	
	public void searchByUserStatus() {
		drpStatus.click();
		enableOpt.click();
		btnSearch.click();
    }
	
	public int getResultCount() {
        return totalRows.size();
    }
	
}

