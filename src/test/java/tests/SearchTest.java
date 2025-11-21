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
import pages.ProductPage;
import pages.SearchResultPage;
import utili.AllureUtils;
@Listeners({AllureTestListener.class})
public class SearchTest extends BaseTest{
	
	HomePage hp;
	ProductPage pg;
	SearchResultPage res;
	
	@BeforeMethod
	public void objInit()
	{
		hp=new HomePage(DriverFactory.getDriver());
		pg=new ProductPage(DriverFactory.getDriver());
		res=new SearchResultPage(DriverFactory.getDriver());
	}

	@Test
	@Step("Search with full name")
	public void searchProduct()
	{
		String keyword="Skinsheen Bronzer Stick";
		hp.searchProduct(keyword);
		String prdName=pg.productDetails();
		System.out.println(prdName);
		Assert.assertEquals(prdName, keyword,"Product not Matching");
		
	}
	@Test
	@Step("Search with partial keyword")
	public void searchProductWithPartial()
	{
		//String partialText="Bronzer";
		//String partialText="shirt";
		String partialText="skin";
		AllureUtils.log("Search using partial text "+partialText);
		hp.searchProduct(partialText);
		if(res.searchHeadFound())
		{
			AllureUtils.log("Search header found");
			if(!res.SearchDataStatus())
				Assert.fail("No search result found for: " + partialText);
			else
				Assert.assertTrue(true, "Search results are displayed.");
			
		}
		else
		{
			AllureUtils.log("Search header NOT found, checking product page.");
			String prdName=pg.productDetails();
			System.out.println(prdName);
			Assert.assertTrue(prdName.toLowerCase().contains(partialText.toLowerCase()), "Product doesnot match the keyword");
		}	
	}
	@Step("Search with wrong keyword")
	@Severity(SeverityLevel.MINOR)
	@Test
	public void searchWithNoMatch()
	{
		AllureUtils.log("Searching with unmatching keyword");
		String keyword="tshirt";
		hp.searchProduct(keyword);
		if(res.SearchDataStatus()==false)

			Assert.assertTrue(true,"No search page found");
		else
		{
			Assert.assertTrue(false,"Shows result for wrong entry");
		}
	}
}
