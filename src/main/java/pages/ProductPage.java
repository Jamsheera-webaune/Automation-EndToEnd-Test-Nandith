package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import driver.DriverFactory;
import io.qameta.allure.Step;

public class ProductPage {

	WebDriver driver;
	
	
	private By productName=By.xpath("//span[@class='bgnone']");
	private By productPrice=By.xpath("//div[@class='productpageprice jumbotron']");
	private By addToCart=By.xpath("//a[normalize-space()='Add to Cart']");
	
	public ProductPage(WebDriver driver)
	{
		this.driver=driver;
	}
	
	
	@Step("get product name")
	public String productDetails()
	{
		String name=driver.findElement(productName).getText();
		return name;
	}
	@Step("Getting product price")
	public String  getProductPrice()
	{
		return driver.findElement(productPrice).getText();
	}
	
	@Step("Clicking cart from product page")
	public void clickAddCart()
	{
		driver.findElement(addToCart).click();
	}
}
