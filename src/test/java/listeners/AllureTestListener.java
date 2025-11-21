package listeners;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.testng.ITestListener;
import org.testng.ITestResult;

import driver.DriverFactory;
import io.qameta.allure.Attachment;

public class AllureTestListener implements ITestListener {
	
	@Attachment(value="Failure screenshot",type="image/png")
	
	public byte[] captureScreenshot(WebDriver driver)
	{
		try {
			return ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
		}
		catch(Exception e)
		{
			System.out.println("Screenshot error → " + e.getMessage());
            return null;
		}
	}
	@Attachment(value="Failure log", type="text/plain")
	
	public String logDetails(String message) {
		return message;
	}
	@Override
	public void onTestFailure(ITestResult result) {
		
		WebDriver driver=DriverFactory.getDriver();
        //System.out.println("Driver in Failure Listener = " + DriverFactory.getDriver());
		System.out.println("Driver in Failure Listener = " + driver);
		logDetails("Test Failed: "+result.getName());
		captureScreenshot(driver);
		
		 /*byte[] img = captureScreenshot();
		    System.out.println("Screenshot bytes = " + (img == null ? "NULL" : img.length));*/
	}


}



