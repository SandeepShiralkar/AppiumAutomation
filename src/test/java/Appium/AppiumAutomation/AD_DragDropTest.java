package Appium.AppiumAutomation;

import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;
import io.appium.java_client.AppiumBy;

public class AD_DragDropTest extends AD_BaseTest {
	
	@Test
	public void DragDrop() throws InterruptedException {
		
		driver.findElement(AppiumBy.accessibilityId("Views")).click();
		Thread.sleep(2000);
		driver.findElement(AppiumBy.accessibilityId("Drag and Drop")).click();
		Thread.sleep(2000);
		WebElement source = driver.findElement(AppiumBy.id("io.appium.android.apis:id/drag_dot_1"));
		
		DragAndDropAction(source, 600, 600);
		//((JavascriptExecutor)driver).executeScript("mobile: dragGesture",
				//ImmutableMap.of("elementId", ((RemoteWebElement) source).getId(), "endX", 600, "endY", 600));
		
		Thread.sleep(2000);
		 String resultText = driver.findElement(AppiumBy.id("io.appium.android.apis:id/drag_result_text")).getText();
		 System.out.println(resultText);
		 
		 // Verify the drag and drop was successful
		 if(resultText.equals("Dropped!")) {
			 System.out.println("Drag and Drop successful!");
		 } else {
			 System.out.println("Drag and Drop failed.");
		 }
		 
		Assert.assertEquals(resultText, "Dropped!");
		
	}

}
