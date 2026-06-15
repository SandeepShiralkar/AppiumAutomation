package Appium.AppiumAutomation;

import org.testng.Assert;
import org.testng.annotations.Test;

public class BR_MobileBrowserTest extends BR_BrowserBaseTest {
	
	@Test
	public void testMobileBrowser() throws InterruptedException {
		
		driver.get("https://www.amazon.com/");
		Thread.sleep(5000);
		
		String pageTitle = driver.getTitle();
		System.out.println("Page Title: " + pageTitle);
		
		Assert.assertTrue(pageTitle.contains("Amazon"), "Page title does not contain 'Amazon'");
		
	}

}
