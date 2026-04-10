package googleAppautomation.GoogleAppsAutomation;

import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.time.Duration;
import java.util.Arrays;

import org.openqa.selenium.By;
import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.Sequence;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;

public class SearchOnGoogleApps {

	AndroidDriver driver;

	@BeforeClass
	
	public static void main(String[] args) throws URISyntaxException, MalformedURLException, InterruptedException {
	
		// 1. Set Desired Capabilities
		UiAutomator2Options caps = new UiAutomator2Options();
		caps.setCapability("platformName", "Android");
		caps.setCapability("appium:platformVersion", "14.0"); // Replace with your Android version
		caps.setCapability("appium:deviceName", "Realme GT 6"); // Replace with your device name (e.g., "Android
		caps.setCapability("appium:automationName", "UiAutomator2"); // Use UiAutomator2 for Android
		caps.setCapability("appium:appPackage", "com.google.android.googlequicksearchbox"); // The package name of the																						// app
		caps.setCapability("appium:appActivity", "com.google.android.googlequicksearchbox.SearchActivity");
		URI url = new URI("http://localhost:4723");
		AndroidDriver driver = new AndroidDriver(url.toURL(), caps);
		Thread.sleep(3000);
		System.out.println("Goole App launched successfully");
		// click on search button
		driver.findElement(By.xpath(
				"(//android.widget.ImageView[@resource-id=\"com.google.android.googlequicksearchbox:id/navigation_bar_item_icon_view\"])[2]"))
				.click();
		// Type text in the textbox
		driver.findElement(By.id("com.google.android.googlequicksearchbox:id/googleapp_search_box"))
				.sendKeys("doremon");
		// Click on the search button in the keyboard
		PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
		Sequence tap = new Sequence(finger, 1);

		tap.addAction(finger.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), 990, 2144));
		tap.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
		tap.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));

		driver.perform(Arrays.asList(tap));
		
	}

	@AfterClass
	public void tearDown() {
		if (driver != null) {
			driver.quit();
		}
	}
}
