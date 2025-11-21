package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import driver.DriverFactory;
import io.qameta.allure.Step;
import utili.AllureUtils;

public class LoginPage {
	
	WebDriver driver;
	
	//locators
	
	private By username=By.id("loginFrm_loginname");
	private By password=By.id("loginFrm_password");
	private By loginbtn=By.xpath("//button[normalize-space()='Login']");
	private By errorMessage=By.xpath("//div[@class='alert alert-error alert-danger']");
	private By continuereg=By.xpath("//button[normalize-space()='Continue']");
	

	public LoginPage(WebDriver driver)
	{
		this.driver=driver;
	}
	
	
	//action methods
	
	@Step("Entering username")
	public void enterUsername(String user)
	{
		AllureUtils.log("Entering username");
		driver.findElement(username).sendKeys(user);
	}
	@Step("Entering password")
	public void enterPassword(String pswd)
	{
		AllureUtils.log("Entering password");
		driver.findElement(password).sendKeys(pswd);
	}
	@Step("clicking login")
	public void clickLogin()
	{
		AllureUtils.log("Clicking login Button");
		driver.findElement(loginbtn).click();
	}
	
	@Step("Get error message")
	public String getError()
	{
		if(driver.findElement(errorMessage).isDisplayed())
			return driver.findElement(errorMessage).getText();
		else
			return("No error messages");
			
		
	}

	@Step("Clicking continue button for registration")
	public void clickRegister()
	{
		driver.findElement(continuereg).click();
	}
}
