package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import driver.DriverFactory;
import io.qameta.allure.Step;

public class SearchResultPage {
	
	WebDriver driver;
	
	
	private By searchHead=By.xpath("//span[@class='maintext']");
	private By resMessage=By.xpath("//*[@id=\"maincontainer\"]/div/div/div/div/div[2]");
	private By Firstproduct=By.xpath("//div[@class='contentpanel']//div[1]//div[2]//a[1]//img[1]");
	
	
	public SearchResultPage(WebDriver driver)
	{
		this.driver=driver;
	}
	@Step("Checking if search header is displayed")
	public boolean searchHeadFound()
	{
		
		return !driver.findElements(searchHead).isEmpty();
	}
	@Step("Checking if result empty message")
	public boolean SearchDataStatus()
	{
		
		String msg = driver.findElement(resMessage).getText().trim();

        // Compare exact message
        if (msg.equalsIgnoreCase("There is no product that matches the search criteria.")) 
           
        	return false; // means no data
        else
        	return true;
		
	}
	
	@Step("Getting the first product")
	public void clickFirstProduct()
	{
		driver.findElement(Firstproduct).click();
	}
}
