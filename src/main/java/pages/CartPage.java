package pages;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import io.qameta.allure.Step;

public class CartPage {
	
	WebDriver driver;
	
	public CartPage(WebDriver driver)
	{
		this.driver=driver;
	}
	
	private By productName=By.xpath("//a[normalize-space()='Skinsheen Bronzer Stick']");
	private By cartCheckout=By.xpath("//*[@id=\"cart_checkout1\"]");
	private By message=By.xpath("//div[@class='contentpanel']");
	private By productList=By.xpath("//div[@class='container-fluid cart-info product-list']");
	private By deleteIcon=By.xpath("//tbody/tr/td[7]/a[1]");
	private By productNameList=By.xpath("/html[1]/body[1]/div[1]/div[2]/div[1]/div[1]/div[1]/form[1]/div[1]/div[1]/table[1]/tbody[1]/tr/td[2]/a");
	
	@Step("Verify product found or not")
	public String isProductPresent()
	{
		return driver.findElement(productName).getText();
	}
	
	@Step("Clicking Checkout")
	public void clickCheckout()
	{
		driver.findElement(cartCheckout).click();
	}
	
	@Step("Checking cart empty message")
	public String getCrtEmpty() throws InterruptedException
	{
		
		Thread.sleep(2000);
		if(driver.findElement(message).isDisplayed())
			return driver.findElement(message).getText();
		else
			return "No message";
	}
	@Step("Checking empty message found")
	public boolean isEmptyMsg()
	{
		return driver.findElement(message).isDisplayed();
	}
	
	@Step("Checking product table present")
	public boolean isProducttableExist()
	{
		return driver.findElements(productList).size()>0;
	}
	@Step("Clear cart")
	
	public void clearCart()
	{
		if(isProducttableExist())
		{
			 while (driver.findElements(deleteIcon).size() > 0) {

		            // Click only the first delete button
		            driver.findElements(deleteIcon).get(0).click();

		           
		            try {
		                Thread.sleep(500);
		            } catch (InterruptedException e) {}
		        }
		}
	}
	
	@Step("Comparing product name")
	public boolean productnameComparison(String prdNameExpected)
	{
		if(!isProducttableExist())
		{
			return false;
		}
			List<WebElement> nameList=driver.findElements(productNameList);
				for(WebElement name:nameList)
				{
					String actual = name.getText().trim();
					if(actual.equalsIgnoreCase(prdNameExpected.trim())) {
						return true;}
					
				}
		return false;
		
	}
	
	
	
}
