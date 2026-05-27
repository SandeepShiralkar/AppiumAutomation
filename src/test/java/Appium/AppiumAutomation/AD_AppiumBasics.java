package Appium.AppiumAutomation;

import java.net.MalformedURLException;
import java.net.URISyntaxException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

import io.appium.java_client.AppiumBy;


public class AD_AppiumBasics extends AD_BaseTest {

	@Test
	public void AppiumTest() throws MalformedURLException, URISyntaxException, InterruptedException {
		
		
		// xpath, accessibility id, id, class name, android uiautomator - are the only locators supported in appium
		
		driver.findElement(AppiumBy.accessibilityId("Preference")).click();
		driver.findElement(By.xpath("//android.widget.TextView[@content-desc='3. Preference dependencies']")).click();
		
//		WebElement checkbox = driver.findElement(By.id("android:id/checkbox"));
//		String isChecked = checkbox.getAttribute("checked");
//		
//		if(isChecked.equals("false")) {
//			checkbox.click();
//		}else {
//			System.out.println("Checkbox is already checked");
//		}
//		driver.findElement(By.xpath("(//android.widget.RelativeLayout)[1]"))
//	    .findElement(By.xpath("android.widget.LinearLayout[@resource-id=\"android:id/widget_frame\"]"))
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		WebElement checkbox = wait.until(
		    ExpectedConditions.elementToBeClickable(
		        AppiumBy.xpath(
		            "(//android.widget.CheckBox[@resource-id='android:id/checkbox'])[1]"
		        )
		    )
		);

		checkbox.click();
		
		//driver.findElement(AppiumBy.id("android:id/checkbox")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//android.widget.TextView[@resource-id=\"android:id/title\" and @text=\"WiFi settings\"]")).click();
		Thread.sleep(2000);
		String alerttitle = driver.findElement(By.id("android:id/alertTitle")).getText();
		assert(alerttitle.equals("WiFi settings"));
		
		driver.findElement(By.id("android:id/edit")).sendKeys("Appium WiFi");
		driver.findElements(AppiumBy.className("android.widget.Button")).get(1).click();
		
	}
}
