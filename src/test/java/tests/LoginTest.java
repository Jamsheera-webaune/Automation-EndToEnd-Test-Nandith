package tests;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import base.BaseTest;
import driver.DriverFactory;
import io.qameta.allure.Allure;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Step;
import listeners.AllureTestListener;
import pages.HomePage;
import pages.LoginPage;
import pages.MyaccountPage;

@Listeners({AllureTestListener.class})
public class LoginTest extends BaseTest{
	
	HomePage hp;
	LoginPage lp;
	MyaccountPage mp;
	@BeforeMethod
	public void objInt()
	{
		hp=new HomePage(DriverFactory.getDriver());
		lp=new LoginPage(DriverFactory.getDriver());
		mp=new MyaccountPage(DriverFactory.getDriver());
		
	}
	@Step("Verify login with Invalid")
	@Severity(SeverityLevel.BLOCKER)
	@Test(priority=2)
	public void verifyLoginWithInvalidCredential()
	{
		hp.clicLogin();
		Allure.step("Entering invalid credentials");
		lp.enterUsername("testuser");
		lp.enterPassword("password");
		lp.clickLogin();
		
		String title=DriverFactory.getDriver().getTitle();;
		Assert.assertEquals(title, "My Account");
	}
	@Step("Verify login with valid")
	@Severity(SeverityLevel.CRITICAL)
	@Test(priority=1)
	public void verifyLoginWithValid() throws InterruptedException
	{
		hp.clicLogin();
		Allure.step("Entering valid credentials");
		lp.enterUsername("aby12");
		lp.enterPassword("aby123");
		lp.clickLogin();
		Thread.sleep(2000);
		String title=DriverFactory.getDriver().getTitle();;
		Assert.assertEquals(title, "My Account");
		
		//with heading
		
		boolean status=mp.myAcntExist();
		Assert.assertTrue(status,"Account does not exist");
		mp.clickLogout();
		
		
	}
	
}
