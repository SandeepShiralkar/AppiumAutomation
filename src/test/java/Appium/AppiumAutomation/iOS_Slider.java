package Appium.AppiumAutomation;

import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import io.appium.java_client.AppiumBy;

public class iOS_Slider extends iOS_BaseTest {
	
	// This is a test class, not a base test
	// We are going to test the slider action on the "Sliders" element in the app
	@Test
	public void SliderTest() {
		
		WebElement slider = driver.findElement(AppiumBy.iOSClassChain("**/XCUIElementTypeSlider[`label == \"AppElem\"`]"));
		slider.sendKeys("0.5");
		Assert.assertEquals(slider.getAttribute("value"), "50%");
		slider.sendKeys("1");
		Assert.assertEquals(slider.getAttribute("value"), "100%");
		
	}

}
