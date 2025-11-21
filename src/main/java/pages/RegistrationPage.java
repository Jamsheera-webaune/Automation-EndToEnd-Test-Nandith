package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

import io.qameta.allure.Step;


public class RegistrationPage {
	
	WebDriver driver;
	
	
	//locators
	
	private By firstName=By.xpath("//input[@id='AccountFrm_firstname']");
	private By lastName=By.xpath("//input[@id='AccountFrm_lastname']");
	private By email=By.xpath("//input[@id='AccountFrm_email']");
	private By address1=By.xpath("//input[@id='AccountFrm_address_1']");
	private By city=By.xpath("//input[@id='AccountFrm_city']");
	private By region=By.xpath("//select[@id='AccountFrm_zone_id']");
	private By post=By.xpath("//input[@id='AccountFrm_postcode']");
	private By country=By.xpath("//select[@id='AccountFrm_country_id']");
	private By loginName=By.xpath("//input[@id='AccountFrm_loginname']");
	private By password=By.xpath("//input[@id='AccountFrm_password']");
	private By cnfirmPas=By.xpath("//input[@id='AccountFrm_confirm']");
	private By policy=By.xpath("//input[@id='AccountFrm_agree']");
	private By submitBtn=By.xpath("//button[normalize-space()='Continue']");
	private By erroralert=By.xpath("//div[@class='alert alert-error alert-danger']");
	
	//constructor
	
	public RegistrationPage(WebDriver driver)
	{
		this.driver=driver;
	}
	
	//Action methods
	
	@Step("Passing mandatory fields")
	public void setMandatoryFields(String fname,String sname,String uemail,String add1,String ucity,String uPost,String logName,String uPassword,String uCpasword)
	{
		driver.findElement(firstName).sendKeys(fname);
		driver.findElement(lastName).sendKeys(sname);
		driver.findElement(email).sendKeys(uemail);
		driver.findElement(address1).sendKeys(add1);
		driver.findElement(city).sendKeys(ucity);
		driver.findElement(post).sendKeys(uPost);
		driver.findElement(loginName).sendKeys(logName);
		driver.findElement(password).sendKeys(uPassword);
		driver.findElement(cnfirmPas).sendKeys(uCpasword);
	}
	
	@Step("Choose country")
	public void setCountry()
	{
		WebElement countryDrp=driver.findElement(country);
		Select cntry=new Select(countryDrp);
		cntry.selectByIndex(2);
	}
	
	@Step("Choose state")
	public void setState() throws InterruptedException
	{
		Thread.sleep(2000);
		WebElement stateDrp=driver.findElement(region);
		Select st=new Select(stateDrp);
		st.selectByIndex(1);
	}
	
	@Step("Agree privacy policy")
	public void acceptPrivacy()
	{
		driver.findElement(policy).click();
	}
	@Step("Clicking submit button")
	public MyaccountPage clickSubmit()
	{
		driver.findElement(submitBtn).click();
		return new MyaccountPage(driver);//return the new my account  page after clicking reg submit
	}

	@Step("Passing data by blank in some mandatory fields")//passing values by missing field first name,email,login name
	public void registerWthoutSomeMandatory(String sname,String add1,String ucity,String uPost,String uPassword,String uCpasword)
	{
		driver.findElement(lastName).sendKeys(sname);
		driver.findElement(address1).sendKeys(add1);
		driver.findElement(city).sendKeys(ucity);
		driver.findElement(post).sendKeys(uPost);
		driver.findElement(password).sendKeys(uPassword);
		driver.findElement(cnfirmPas).sendKeys(uCpasword);
	}
	@Step("Checking error message")
	public boolean isErrorDisplays()
	{
		return driver.findElement(erroralert).isDisplayed();
	}
	@Step("get error message")
	public String getErroralert()
	{
		return driver.findElement(erroralert).getText();
	}
	
	
	
	//full register action with mandatory fields
	public MyaccountPage registerNewUser(String fname,String sname,String uemail,String add1,String ucity,String uPost,String logName,String uPassword,String uCpasword) throws InterruptedException
	{
		setMandatoryFields(fname, sname, uemail, add1, ucity, uPost, logName,uPassword, uCpasword);
		setCountry();
		setState();
		acceptPrivacy();
		return clickSubmit();
	}
	
}
