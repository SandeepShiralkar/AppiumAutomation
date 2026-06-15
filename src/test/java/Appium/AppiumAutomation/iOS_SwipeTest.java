package Appium.AppiumAutomation;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

import io.appium.java_client.AppiumBy;



public class iOS_SwipeTest extends iOS_BaseTest {
	
	// This is a test class, not a base test
	// We are going to test the slider action on the "Sliders" element in the app
	@Test
	public void SwipeTest() {
		
		Map<String, String> params = new HashMap<String,String>();
		params.put("bundleId", "com.apple.mobileslideshow");
		driver.executeScript("mobile: launchApp", params);
		
		driver.findElement(AppiumBy.iOSNsPredicateString("label == \"All Photos\"")).click();
		List<WebElement> photos = driver.findElements(AppiumBy.iOSClassChain("**/XCUIElementTypeCell"));
		System.out.println("Number of photos: " + photos.size());
		driver.findElement(By.xpath("//XCUIElementTypeCell[1]")).click();
		for(int i=0; i<photos.size(); i++) {
			System.out.println(driver.findElement(By.xpath("//XCUIElementTypeNavigationBar")).getAttribute("name"));
			Map<String, Object> params1 = new HashMap<String, Object>();
			params1.put("direction", "left");
			driver.executeScript("mobile: swipe", params1);
		}
		
		driver.navigate().back();
		driver.findElement(AppiumBy.accessibilityId("Albums")).click();
		
	}

}
