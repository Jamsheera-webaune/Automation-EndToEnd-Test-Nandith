package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import io.qameta.allure.Step;

public class CheckoutPage {

	WebDriver driver;
	
	
	private By orderSummeryHead=By.xpath("//span[normalize-space()='Order Summary']");
	private By cnmOrder=By.xpath("//*[@id=\"checkout_btn\"]");
	
	
	public CheckoutPage(WebDriver driver)
	{
		this.driver=driver;
	}
	
	public boolean isOrderSummeryExist()
	{
		if(driver.findElement(orderSummeryHead).isDisplayed())
			return true;
		else
			return false;	
	}
	@Step("Clicking Confirm order")
	public void clickConfirmOder()
	{
		driver.findElement(cnmOrder).click();
	}
	
}
