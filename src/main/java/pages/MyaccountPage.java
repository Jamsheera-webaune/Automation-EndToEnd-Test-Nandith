package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import driver.DriverFactory;
import io.qameta.allure.Step;

public class MyaccountPage {
	
	WebDriver driver;
	
	private By myAcntHead=By.xpath("//span[@class='maintext']");
	//private By logout=By.xpath("//a[@href='https://automationteststore.com/index.php?rt=account/logout'][normalize-space()='']");
	private By profileName=By.xpath("//span[@class='subtext']");
	private By logo=By.xpath("//img[@title='Automation Test Store']");
	private By searchBar=By.xpath("//input[@id='filter_keyword']");
	private By cartIcon=By.xpath("//a[@class='dropdown-toggle']//i[@class='fa fa-shopping-cart fa-fw']");

	private By checkout=By.xpath("//li[@class='dropdown']//span[@class='menu_text'][normalize-space()='Checkout']");
	
	private By logout=By.linkText("Logoff");
	
	
	//success message after registration only once
	private By successMsg=By.xpath("//span[@class='maintext']");
	
	
	public MyaccountPage(WebDriver driver)
	{
		this.driver=driver;
	}
	
	@Step("Verify my account Header present")
	public boolean myAcntExist()
	{
		if(driver.findElement(myAcntHead).isDisplayed())
		return true;
	else 
		return false;
		
	}
	@Step("Verify the presentce of Profile Name")
	public boolean isProfileNameExist()
	{
		if(driver.findElement(profileName).isDisplayed())
			return true;
		else
			return false;
	}
	@Step("Verify presence of logo")
	public boolean isLogoDisplay()
	{
		if(driver.findElement(logo).isDisplayed())
			return true;
		else
			return false;
	}
	@Step("Verify presence of checkOut")
	public boolean isCheckoutdisplays()
	{
		if(driver.findElement(checkout).isDisplayed())
			return true;
		else
			return false;
	}
	@Step("Verify presence of cart icon")
	public boolean isCartDisplays()
	{
		if(driver.findElement(cartIcon).isDisplayed())
			return true;
		else
			return false;
	}
	@Step("clicking logout")
	public void clickLogout()
	{
		driver.findElement(logout).click();
	}
	@Step("Clicking checkout")
	public void clickCheckout()
	{
		driver.findElement(checkout).click();
	}
	@Step("Clicking cart icon")
	public void clickCart() throws InterruptedException
	{
		Thread.sleep(2000);
		driver.findElement(cartIcon).click();
	}

	//get success message
	public String getSuccessMsg()
	{
		return driver.findElement(successMsg).getText();
	}
	//check success message
	public boolean isSuccessMaessage()
	{
		return driver.findElement(successMsg).isDisplayed();
	}
	//is logout present
	public boolean isLogoutPresent() throws InterruptedException
	{
		Thread.sleep(2000);
		return driver.findElement(logout).isDisplayed();
	}
	
}
