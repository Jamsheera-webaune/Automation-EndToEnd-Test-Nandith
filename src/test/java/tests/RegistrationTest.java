package tests;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import base.BaseTest;
import driver.DriverFactory;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Step;
import listeners.AllureTestListener;
import pages.HomePage;
import pages.LoginPage;
import pages.MyaccountPage;
import pages.RegistrationPage;
import utili.AllureUtils;
import utili.DataGenerator;


@Listeners({AllureTestListener.class})
public class RegistrationTest extends BaseTest{
	
	HomePage hp;
	LoginPage lp;
	RegistrationPage rp;
	MyaccountPage mp;
	
	
	String email = DataGenerator.getRandomEmail();
	String logname = DataGenerator.getRandomName();
	
	@BeforeMethod
	public void objInit()
	{
		hp=new HomePage(DriverFactory.getDriver());
		lp=new LoginPage(DriverFactory.getDriver());
		rp=new RegistrationPage(DriverFactory.getDriver());
	}
	
	@Step("Register by valid mandatory fields")
	@Severity(SeverityLevel.NORMAL)
	@Test(priority=1)
	public void verifyRegWithvaliddata() throws InterruptedException
	{
		hp.clicLogin();
		lp.clickRegister();
		
		//accessing my account page elements after registration
		mp=rp.registerNewUser("Testuser2", "TSU", email, "abc", "city1", "2321", logname, "12345678", "12345678");
		//Assert by logout option
		Assert.assertTrue(mp.isLogoutPresent(), "Logout button not visible – user may not be logged in");
		//Assert by success message presence
		Assert.assertTrue(mp.isSuccessMaessage(), "Success message not displayed!");
		//Assert by success message comparison
		Assert.assertTrue(mp.getSuccessMsg().toLowerCase().contains("your account has been created"), "Success message text mismatch!");
		
		AllureUtils.log("Registration sucessfull");
	}
	
	@Step("Registration by missing mandatory")
	@Severity(SeverityLevel.CRITICAL)
	@Test(priority=2)
	public void verifyRegWithMissingData()
	{
		hp.clicLogin();
		lp.clickRegister();
		rp.registerWthoutSomeMandatory("Testuser3", "add1", "citytest", "5654", "12345678", "12345678");
		rp.acceptPrivacy();
		rp.clickSubmit();
		AllureUtils.log("Checking error message");
		//Assert by presence
		Assert.assertTrue(rp.isErrorDisplays(), "No error message found");
		AllureUtils.log("Error message displayed");
		
	}
	
}
