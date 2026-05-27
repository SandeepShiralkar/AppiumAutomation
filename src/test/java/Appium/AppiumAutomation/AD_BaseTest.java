package Appium.AppiumAutomation;

import java.io.File;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebElement;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.ITestContext;

import com.google.common.collect.ImmutableMap;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import io.appium.java_client.service.local.AppiumDriverLocalService;
import io.appium.java_client.service.local.AppiumServiceBuilder;

public class AD_BaseTest {
	// This is a base test class, not a test itself
	
	public AndroidDriver driver;
	public AppiumDriverLocalService service;
	
	@BeforeClass
	public void ConfigureAppium(ITestContext context) throws MalformedURLException, URISyntaxException {
	
			service = new AppiumServiceBuilder().withAppiumJS(new File("C:\\Users\\sande\\AppData\\Roaming\\npm\\node_modules\\appium\\build\\lib\\main.js"))
				.withIPAddress("127.0.0.1").usingPort(4723).build();
			service.start();
			
			UiAutomator2Options options = new UiAutomator2Options();
			options.setDeviceName("Pixel10Emulator");
			
			// Get the test method name and select appropriate APK
			
			
			
			options.setApp("C:\\Users\\sande\\eclipse-workspace\\AppiumAutomation\\AppiumAutomation\\src\\test\\java\\resources\\ApiDemos-debug.apk");
						
			
			// download the chromeDriver executable and set the path here if you want to test on chrome browser in case of hybrid app
			//options.setChromedriverExecutable("C:\\Users\\sande\\eclipse-workspace\\AppiumAutomation\\AppiumAutomation\\src\\test\\java\\resources\\chromedriver.exe");
			
			options.setAutoGrantPermissions(true);
			options.setCapability("adbExecTimeout", 60000);
			options.setCapability("appWaitDuration", 60000);
			options.setCapability("uiautomator2ServerLaunchTimeout", 120000);
			
			driver = new AndroidDriver(new URI("http://127.0.0.1:4723").toURL(), options);
		
	}
	
	public void LongPressAction(WebElement element) {
		
		((JavascriptExecutor)driver).executeScript("mobile: longClickGesture", ImmutableMap.of("elementId", ((RemoteWebElement) element).getId(), "duration", 2000));
		
	}
	
	public void SwipeAction(WebElement element, String direction) {
		
		((JavascriptExecutor)driver).executeScript("mobile: swipeGesture", ImmutableMap.of(
				"elementId", ((RemoteWebElement)element).getId(),
				"direction", direction,
				"percent", 0.75
		));
		
	}
	
	public void DragAndDropAction(WebElement source, int endX, int endY) {
		
		((JavascriptExecutor)driver).executeScript("mobile: dragGesture",
				ImmutableMap.of("elementId", ((RemoteWebElement) source).getId(), "endX", 600, "endY", 600));
		
	}
	
	
	@AfterClass
	public void tearDown() {
	
		driver.quit();
		service.stop();
		
	}
	

}