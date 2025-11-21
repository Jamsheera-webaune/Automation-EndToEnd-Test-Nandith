package tests;

import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import base.BaseTest;
import driver.DriverFactory;
import io.qameta.allure.Step;
import pages.HomePage;
import pages.LoginPage;
import pages.MyaccountPage;
import utili.AllureUtils;

public class UserHomePageTest extends BaseTest{


HomePage hp;
LoginPage lp;
MyaccountPage mp;

String validUsername="aby12";
String validPassword="aby123";

@BeforeMethod
public void objInit()
{
hp=new HomePage(DriverFactory.getDriver());
lp=new LoginPage(DriverFactory.getDriver());
mp=new MyaccountPage(DriverFactory.getDriver());



//user login
hp.clicLogin();
lp.enterUsername(validUsername);
lp.enterPassword(validPassword);
lp.clickLogin();
}

@Step("Verify Bsic UI elements in user Home")
@Test
public void VerifyUIElements()
{
AllureUtils.log("Checking basic UI elements on user home");

SoftAssert soft=new SoftAssert();
soft.assertTrue(mp.isLogoDisplay(),"Logo not found");
soft.assertTrue(mp.isProfileNameExist(), "Name not found");
soft.assertTrue(mp.isCartDisplays(), "Cart icon not found");
soft.assertTrue(mp.isCheckoutdisplays(), "Checkout option not found");
soft.assertAll();

}



}
