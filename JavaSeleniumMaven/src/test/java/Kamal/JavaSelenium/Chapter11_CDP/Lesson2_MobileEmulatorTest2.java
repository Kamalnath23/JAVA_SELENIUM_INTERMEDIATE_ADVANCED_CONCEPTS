package Kamal.JavaSelenium.Chapter11_CDP;

import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.devtools.DevTools;
import org.openqa.selenium.devtools.v139.emulation.Emulation;
import org.testng.annotations.BeforeTest;
//import org.seleniumhq.selenium:selenium-devtools-v145:4.35.0;

public class Lesson2_MobileEmulatorTest2 {
	ChromeDriver driver;
	DevTools devTools;

	@Test
	public void mobileEmulatorTest() throws InterruptedException {
		driver.get("https://www.rahulshettyacademy.com/angularAppdemo/");
		Thread.sleep(4000);
		System.out.println("Title of the page: " + driver.getTitle());
		WebElement togglerIcon = driver.findElement(By.cssSelector(".navbar-toggler-icon"));
		togglerIcon.click();

		Thread.sleep(2200);
		WebElement lib = driver.findElement(By.linkText("Library"));
		lib.click();

	}

	@BeforeTest
	public void beforeTest() throws InterruptedException {
		Map<String, String> mobileEmulation = new HashMap<>();
	    mobileEmulation.put("deviceName", "iPhone 12 Pro");

		ChromeOptions options = new ChromeOptions();
		options.addArguments("--remote-allow-origins=*"); // Required for Chrome version 111 and above. Also for
		// selenium 4.25+
		options.addArguments("start-maximized"); // To maximize the browser window
		options.addArguments("--disable-gpu"); // applicable to Windows OS only // disable GPU acceleration
		options.addArguments("--no-sandbox"); // Bypass OS security model, required for running as root in Docker
		options.addArguments("--disable-dev-shm-usage"); // overcome limited resource problems in Docker
		 options.setExperimentalOption("mobileEmulation", mobileEmulation); //check the device name in the list of supported devices by chrome dev tools protocol
		// Setup the correct chromedriver binary using WebDriverManager
		//WebDriverManager.chromedriver().setup();
		try {
			driver = new ChromeDriver(options); // Launch Chrome browser with specified options
		} finally {
			if (driver != null) {
				// driver.quit(); //Close the browser to avoid leftover processes
			}
		}

	}

}
