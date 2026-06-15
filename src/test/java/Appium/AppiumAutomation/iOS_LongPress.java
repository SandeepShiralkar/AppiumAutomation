package Appium.AppiumAutomation;

import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebElement;
import org.testng.annotations.Test;

import io.appium.java_client.AppiumBy;

public class iOS_LongPress extends iOS_BaseTest {
	
	// This is a test class, not a base test
	// We are going to test the long press action on the "Steppers" element in the app
	
	@Test
	public void LongPressTest() {
		
		driver.findElement(AppiumBy.accessibilityId("Steppers")).click();
		
		WebElement increment = driver.findElement(AppiumBy.iOSClassChain("**/XCUIElementTypeButton[`label == \"Increment\"`]"));
		Map<String, Object> params = new HashMap<>();
		params.put("elementId", ((RemoteWebElement) increment).getId());
		params.put("duration", 2000);
		
		driver.executeScript("mobile: touchAndHold", params);
		
	}

}
