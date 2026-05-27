package Appium.AppiumAutomation;
import java.time.Duration;

import org.openqa.selenium.By;

import org.openqa.selenium.WebElement;

import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;


import io.appium.java_client.AppiumBy;

public class AD_LongPress extends AD_BaseTest {
	
	@Test
	public void longPressTest() throws InterruptedException {
		
		driver.findElement(AppiumBy.accessibilityId("Views")).click();
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		
		WebElement expList = wait.until(
			    ExpectedConditions.elementToBeClickable(
			    		AppiumBy.accessibilityId("Expandable Lists"))
		);
		expList.click();
		Thread.sleep(2000);
		//driver.findElement(AppiumBy.accessibilityId("Expandable Lists")).click();
		String label = driver.findElement(AppiumBy.accessibilityId("1. Custom Adapter")).getText();
		
		Assert.assertEquals(label, "1. Custom Adapter");
		
		driver.findElement(AppiumBy.accessibilityId("1. Custom Adapter")).click();
		WebElement element = driver.findElement(By.xpath("//android.widget.TextView[@text='People Names']"));
		LongPressAction(element);
		
		//((JavascriptExecutor)driver).executeScript("mobile: longClickGesture", ImmutableMap.of("elementId", ((RemoteWebElement) element).getId(), "duration", 2000));
		
//		TouchAction touchAction = new TouchAction(driver);
//		touchAction.longPress(LongPressOptions.longPressOptions().withElement(ElementOption.element(element)).withDuration(Duration.ofSeconds(2))).release().perform();
//		
		String alertTitle = driver.findElement(By.id("android:id/title")).getText();
		Assert.assertEquals(alertTitle, "Sample menu");
		Assert.assertTrue(driver.findElement(By.xpath("//android.widget.TextView[@text='Sample menu']")).isDisplayed());
	}

}
