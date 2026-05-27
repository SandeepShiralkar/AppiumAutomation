package Appium.AppiumAutomation;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import io.appium.java_client.AppiumBy;

public class GS_eCommerce_TC1_ProductAndCartCompare extends GS_BaseTest {
	
	public String productName;

	// This is a test class, it will contain test methods
	@Test
	public void FillForm() throws InterruptedException {
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
		
		// Wait for name field to be visible and send keys
		wait.until(ExpectedConditions.elementToBeClickable(
				By.id("com.androidsample.generalstore:id/nameField")))
			.sendKeys("Sandeep");
		
		driver.hideKeyboard();
		
		// Wait for female radio button to be clickable
		wait.until(ExpectedConditions.elementToBeClickable(
				By.id("com.androidsample.generalstore:id/radioFemale"))).click();
		
		
		wait.until(ExpectedConditions.elementToBeClickable(
		        By.xpath("//android.widget.TextView[@resource-id='android:id/text1']"))).click();
		
		// Wait for country spinner to be clickable
//		wait.until(ExpectedConditions.elementToBeClickable(By.id("com.androidsample.generalstore:id/spinnerCountry"))).click();
		
		
		WebElement countryOption = driver.findElement(
				AppiumBy.androidUIAutomator(
						"new UiScrollable(new UiSelector().scrollable(true)).scrollIntoView(new UiSelector().text(\"Brazil\"))"));
		countryOption.click();
		
		System.out.println("Country option found and clicked: " + countryOption.getText());
			
		
		// Wait for Let's Shop button to be clickable
		wait.until(ExpectedConditions.elementToBeClickable(
				By.id("com.androidsample.generalstore:id/btnLetsShop"))).click();
			
		
//		String toastermsg = driver.findElement(By.xpath("//android.widget.Toast[1]")).getAttribute("name");

		//Or with wait
//		String toastermsg = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//android.widget.Toast[1]"))).getAttribute("text");
//		Assert.assertEquals(toastermsg, "Please enter your name");
		
		Thread.sleep(2000);
		
		//confirming that we are on the products page
		String pageName = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("com.androidsample.generalstore:id/toolbar_title"))).getText();
		System.out.println("Page Name: " + pageName);
		Assert.assertEquals(pageName, "Products");
		
		driver.findElement(AppiumBy.androidUIAutomator("new UiScrollable(new UiSelector().scrollable(true)).scrollIntoView(new UiSelector().text(\"Jordan 6 Rings\"));"));
		
		int productCount = driver.findElements(By.id("com.androidsample.generalstore:id/productName")).size();
		
		System.out.println("Total products found: " + productCount);
		
		//iterating through the products and adding the desired product to cart
		for(int i=0; i<productCount; i++) {
			productName = driver.findElements(By.id("com.androidsample.generalstore:id/productName")).get(i).getText();
			
			System.out.println("Product Name: " + productName);
			
			if(productName.equals("Jordan 6 Rings")) {
				driver.findElements(By.id("com.androidsample.generalstore:id/productAddCart")).get(i).click();
				break;
			}
		}
		
		// clicking on cart icon and confirming that the same product is added to cart
		driver.findElement(By.id("com.androidsample.generalstore:id/appbar_btn_cart")).click();
		Thread.sleep(2000);
		
		//user is on cart page, confirming that the product added to cart is the same as selected before
		wait.until(ExpectedConditions.attributeContains(driver.findElement(By.id("com.androidsample.generalstore:id/toolbar_title")), "text", "Cart"));
		Thread.sleep(2000);
		String cartProductName = driver.findElement(By.id("com.androidsample.generalstore:id/productName")).getText();
		System.out.println("Product in Cart: " + cartProductName);
		System.out.println("Expected Product: " + productName);
		Assert.assertEquals(cartProductName, productName);
		
		//
		
		Thread.sleep(3000);
		
	}

}
