package Appium.AppiumAutomation;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import io.appium.java_client.AppiumBy;

public class AD_SwipeTest extends AD_BaseTest {
	
	@Test
	public void swipe() throws InterruptedException {
		
		driver.findElement(AppiumBy.accessibilityId("Views")).click();
		Thread.sleep(2000);
		driver.findElement(AppiumBy.accessibilityId("Gallery")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//android.widget.TextView[@text='1. Photos']")).click();
		Thread.sleep(2000);
		WebElement firstImage = driver.findElement(By.xpath("(//android.widget.ImageView)[1]"));
		Thread.sleep(2000);
		Assert.assertEquals(driver.findElement(By.xpath("(//android.widget.ImageView)[1]")).getAttribute("focusable"),"true");
		
		// Swipe from right to left
		
		SwipeAction(firstImage, "left");
			Thread.sleep(1000);
		
		
		Assert.assertEquals(driver.findElement(By.xpath("(//android.widget.ImageView)[1]")).getAttribute("focusable"),"false");
		
		
	}

}
