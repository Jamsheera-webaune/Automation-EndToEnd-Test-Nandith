package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import io.qameta.allure.Step;

public class OrderConfirmPage {

	WebDriver driver;
	
	private By orderConfirmMessage=By.xpath("//span[@class='maintext']");
	
	
	public OrderConfirmPage(WebDriver driver)
	{
		this.driver=driver;
	}
	
	@Step("Checking order confirmmation message")
	public boolean isConfirmMsgPresent()
	{
		if(driver.findElement(orderConfirmMessage).isDisplayed())
			return true;
		else
			return false;
	}
	public String getConfirmMessage()
	{
		if(driver.findElement(orderConfirmMessage).isDisplayed())
			return driver.findElement(orderConfirmMessage).getText();
		else
			return "No Message";
	}
}
	

