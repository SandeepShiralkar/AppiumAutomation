package Appium.AppiumAutomation;

import org.testng.annotations.Test;
import io.appium.java_client.AppiumBy;

public class AD_ScrollTest extends AD_BaseTest {
	
	@Test
	public void longPressTest() throws InterruptedException {
		
		driver.findElement(AppiumBy.accessibilityId("Views")).click();
		Thread.sleep(2000);
		driver.findElement(AppiumBy.androidUIAutomator("new UiScrollable(new UiSelector()).scrollIntoView(text(\"WebView\"));")).click();
		
	}

}
