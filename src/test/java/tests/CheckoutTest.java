package tests;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import base.BaseTest;
import driver.DriverFactory;
import io.qameta.allure.Step;
import listeners.AllureTestListener;
import pages.CartPage;
import pages.CheckoutPage;
import pages.HomePage;
import pages.LoginPage;
import pages.MyaccountPage;
import pages.OrderConfirmPage;
import utili.AllureUtils;

@Listeners({AllureTestListener.class})
public class CheckoutTest extends BaseTest{
	
	HomePage hp;
	LoginPage lp;
	MyaccountPage mp;
	CartPage cp;
	CheckoutPage ckp;
	OrderConfirmPage ordpg;
	
	String validUsername="aby12";
	String validPassword="aby123";
	
	@BeforeMethod
	public void objInit()
	{
		hp=new HomePage(DriverFactory.getDriver());
		lp=new LoginPage(DriverFactory.getDriver());
		mp=new MyaccountPage(DriverFactory.getDriver());
		cp=new CartPage(DriverFactory.getDriver());
		ckp=new CheckoutPage(DriverFactory.getDriver());
		ordpg=new OrderConfirmPage(DriverFactory.getDriver());
		
		
		AllureUtils.log("Login");
		hp.clicLogin();
		lp.enterUsername(validUsername);
		lp.enterPassword(validPassword);
		lp.clickLogin();
	}
	@Step("Verifying checkout functionality")
	@Test(priority=1)
	public void verifyCheckout() throws InterruptedException
	{
		
		AllureUtils.log("Checkout");
		mp.clickCart();
		cp.clickCheckout();
		AllureUtils.log("Checkout page reached");
		Assert.assertTrue(ckp.isOrderSummeryExist(),"Oder Summery not found");
		AllureUtils.log("Order summary found");
		
	}
	
	@Step("Verify order confirmation")
	@Test(priority=2)
	public void verifyOrderConfirmation() throws InterruptedException
	{
		AllureUtils.log("Checkout");
		mp.clickCart();
		cp.clickCheckout();
		AllureUtils.log("Checkout page reached");
		Assert.assertTrue(ckp.isOrderSummeryExist(),"Oder Summery not found");
		AllureUtils.log("Confirm order");
		ckp.clickConfirmOder();
		AllureUtils.log("Clicked confirm order");
		Assert.assertTrue(ordpg.isConfirmMsgPresent(), "Confirmation message not found");
		String msg=ordpg.getConfirmMessage();
		AllureUtils.log("Message found "+msg);
		Assert.assertTrue(msg.contains("Order Has Been Processed"), "Invalid message");
	}

}
