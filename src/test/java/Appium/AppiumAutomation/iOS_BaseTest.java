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
import io.appium.java_client.ios.options.XCUITestOptions;
import io.appium.java_client.service.local.AppiumDriverLocalService;
import io.appium.java_client.service.local.AppiumServiceBuilder;

public class iOS_BaseTest {
	// This is a base test class, not a test itself
	
	public AndroidDriver driver;
	public AppiumDriverLocalService service;
	
	@BeforeClass
	public void ConfigureAppium(ITestContext context) throws MalformedURLException, URISyntaxException {
	
			service = new AppiumServiceBuilder().withAppiumJS(new File("C:\\Users\\sande\\AppData\\Roaming\\npm\\node_modules\\appium\\build\\lib\\main.js"))
				.withIPAddress("127.0.0.1").usingPort(4723).build();
			service.start();
			
			XCUITestOptions options = new XCUITestOptions();
			options.setDeviceName("iPhone 13 Pro");
			options.setApp("C:\\Program Files\\ios-uicatalog-master\\UIKitCatalog\\UIKitCatalog.xcodeproj\\build\\Debug-iphonesimulator\\UIKitCatalog.app");
			
			//options.setApp("C:\\Users\\sande\\eclipse-workspace\\AppiumAutomation\\AppiumAutomation\\src\\test\\java\\resources\\TestApp 3.apk");
			options.setPlatformVersion("15.5");
			//Appium -> WebdriverAgent -> xcodebuild -> Simulator -> IOSApp
			options.setWdaLaunchTimeout(Duration.ofSeconds(20));
			
			
			driver = new AndroidDriver(new URI("http://127.0.0.1:4723").toURL(), options);
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
	}
	
	
	
	
	@AfterClass
	public void tearDown() {
	
		driver.quit();
		service.stop();
		
	}
	

}