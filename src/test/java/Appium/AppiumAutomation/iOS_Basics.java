package Appium.AppiumAutomation;

import org.testng.annotations.Test;

import io.appium.java_client.AppiumBy;

public class iOS_Basics extends iOS_BaseTest {
	
	// This is a test class, not a base test. It extends the base test class to use the setup and teardown methods.
	@Test
	public void IOSBasicsTest() {
		driver.findElement(AppiumBy.accessibilityId("Activity Indicators")).click();
		// xpath is not recommended for iOS, as it is not stable and can break easily. It is better to use accessibility id or class name.
		//driver.findElement(By.xpath("//XCUIElementTypeStaticText[@name='Text Entry']")).click();
		driver.findElement(AppiumBy.iOSClassChain("**/XCUIElementTypeStaticText[`label == 'Text Entry'`]")).click();
		driver.findElement(AppiumBy.iOSClassChain("**/XCUIElementTypeStaticText[`label == 'Text Entry'`]")).sendKeys("Hello World");
		driver.findElement(AppiumBy.accessibilityId("OK")).click();
		
		driver.findElement(AppiumBy.iOSNsPredicateString("type == 'XCUIElementTypeStaticText' AND value	BEGINSWITH[c] 'Confirm'")).click();
		driver.findElement(AppiumBy.iOSNsPredicateString("label == 'Confirm'")).click();
		
		
	}

}
