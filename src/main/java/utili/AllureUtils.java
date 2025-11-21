package utili;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import io.qameta.allure.Allure;
import io.qameta.allure.Attachment;
import io.qameta.allure.Step;

public class AllureUtils {

	@Step("{message}")
	public static void log(String message) {
		System.out.println(message);  // This will also appear in Allure log
        Allure.addAttachment("Log Message", message); // Adds message as attachment
	}
	
	@Attachment(value="Step Screenshot",type="image/png")
	public static byte[] takeScreenshot(WebDriver driver)
	{
		return ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
	}
	
}