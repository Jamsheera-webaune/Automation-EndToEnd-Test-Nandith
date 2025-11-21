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
import pages.HomePage;
import pages.LoginPage;
import pages.MyaccountPage;
import pages.ProductPage;
import pages.SearchResultPage;
import utili.AllureUtils;


@Listeners({AllureTestListener.class})
public class CartTest extends BaseTest{
	
	HomePage hp;
	ProductPage pg;
	SearchResultPage sp;
	LoginPage lp;
	MyaccountPage mp;
	CartPage cp;
	String validUsername="aby12";
	String validPassword="aby123";
	
	@BeforeMethod
	public void objInit()
	{
		hp=new HomePage(DriverFactory.getDriver());
		pg=new ProductPage(DriverFactory.getDriver());
		sp=new SearchResultPage(DriverFactory.getDriver());
		lp=new LoginPage(DriverFactory.getDriver());
		mp=new MyaccountPage(DriverFactory.getDriver());
		cp=new CartPage(DriverFactory.getDriver());
		
		
		hp.clicLogin();
		lp.enterUsername(validUsername);
		lp.enterPassword(validPassword);
		lp.clickLogin();
	}
	
	@Step("Search and add a product to cart")
	@Test(priority=1)
	public void verifyAddProductToCart()
	{
		AllureUtils.log("Adding a product after search");
		String product="Skin";
		hp.searchProduct(product);
		String title=driver.getTitle();
		if(title.equalsIgnoreCase("search"))
		{
			sp.clickFirstProduct();
			pg.clickAddCart();
		}
		else if(title.equalsIgnoreCase(product))
		{
			pg.clickAddCart();
		}
		else
			Assert.fail("add to cart not found");
	}
	
	
	@Test(priority=3)
	public void verifyCartEmpty() throws InterruptedException
	{
		mp.clickCart();
		if(cp.getCrtEmpty().contains("Your shopping cart is empty"))
		{
		String cartMessage=cp.getCrtEmpty();
		AllureUtils.log("Get cart message"+cartMessage);
		Assert.assertTrue(cartMessage.contains("Your shopping cart is empty"), "Cart contains data");
		}
		else
		{
			cp.clearCart();
			String cartMessage=cp.getCrtEmpty();
			AllureUtils.log("Get cart message"+cartMessage);
			Assert.assertTrue(cartMessage.contains("Your shopping cart is empty"), "Cart contains data");
		}
	}

	@Step("Verify cart product details")
	@Test(priority=2)
	
	public void verifyCartContainsAddedproduct() throws InterruptedException
	{
		String product="Skinsheen Bronzer Stick";
		//search product
		hp.searchProduct(product);
		//Get product details
		String productname=pg.productDetails();
		String price=pg.getProductPrice();
		//Add to cart
		pg.clickAddCart();
		
		//go to cart
		mp.clickCart();
		AllureUtils.log("Comparing added product");
		Assert.assertTrue(cp.productnameComparison(productname), "product not found in cart");
		AllureUtils.log("Product found in cart");	
		
		
	}
	
	
	
}
