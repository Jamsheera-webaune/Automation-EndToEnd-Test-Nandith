package driver;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;
public class DriverFactory {

	private static ThreadLocal<WebDriver> tlDriver = new ThreadLocal<>();
	
	public static WebDriver initDriver()
	{
		WebDriverManager.chromedriver().setup();
		tlDriver.set(new ChromeDriver());
		tlDriver.get().manage().window().maximize();
		return tlDriver.get();
	}
	
	public static WebDriver getDriver()
	{
		return tlDriver.get();
	}
	
}

