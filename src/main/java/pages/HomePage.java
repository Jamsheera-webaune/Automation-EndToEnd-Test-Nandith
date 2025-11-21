package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;

import driver.DriverFactory;
import io.qameta.allure.Step;
import utili.AllureUtils;

public class HomePage {

	private WebDriver driver;
	
	private By login=By.xpath("//a[normalize-space()='Login or register']");
	private By search=By.id("filter_keyword");
		
	public HomePage(WebDriver driver)
	{
		this.driver=driver;
	}
	
    @Step("Clicking on Login link")
	public void clicLogin()
	{
		AllureUtils.log("Clicking Login Link");
		driver.findElement(login).click();
		
	}
	public void searchProduct(String keyword)
	{
		driver.findElement(search).sendKeys(keyword,Keys.ENTER);
	}
}
