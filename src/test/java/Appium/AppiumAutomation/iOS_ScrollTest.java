package Appium.AppiumAutomation;

import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import io.appium.java_client.AppiumBy;

public class iOS_ScrollTest extends iOS_BaseTest {
	
	// This is a test class, not a base test
	// We are going to test the scroll action on the "Steppers" element in the app
	
	@Test
	public void ScrollTest() {
		
		WebElement scrollTest = driver.findElement(AppiumBy.accessibilityId("Web View"));
		Map<String, Object> params = new HashMap<>();
		params.put("Direction", "down");
		params.put("elementId", ((RemoteWebElement) scrollTest).getId());
		
		driver.executeScript("mobile: scroll", params);
		driver.findElement(AppiumBy.accessibilityId("Web View")).click();
		driver.findElement(By.xpath("//XCUIElementTpeButton[@name='UIKitCatalog']")).click();
		driver.findElement(AppiumBy.accessibilityId("Picker View")).click();
		driver.findElement(AppiumBy.iOSClassChain("**/XCUIElementTypePickerWheel[`label == \"Green color component value\"`]")).sendKeys("125");
		driver.findElement(AppiumBy.iOSClassChain("**/XCUIElementTypePickerWheel[`label == \"Red color component value\"`]")).sendKeys("125");
		driver.findElement(AppiumBy.iOSClassChain("**/XCUIElementTypePickerWheel[`label == \"Blue color component value\"`]")).sendKeys("125");
		
		String greenValue = driver.findElement(AppiumBy.iOSClassChain("**/XCUIElementTypePickerWheel[`label == \"Green color component value\"`]")).getAttribute("value");
		Assert.assertEquals(greenValue, "125");
		
	}

}
