package Kamal.JavaSelenium.Chapter11_CDP;

import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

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

public class Lesson1_MobileEmulatorTest {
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
		ChromeOptions options = new ChromeOptions();
		options.addArguments("--remote-allow-origins=*"); // Required for Chrome version 111 and above. Also for
		// selenium 4.25+
		options.addArguments("start-maximized"); // To maximize the browser window
		options.addArguments("--disable-gpu"); // applicable to Windows OS only // disable GPU acceleration
		options.addArguments("--no-sandbox"); // Bypass OS security model, required for running as root in Docker
		options.addArguments("--disable-dev-shm-usage"); // overcome limited resource problems in Docker

		// Setup the correct chromedriver binary using WebDriverManager
		//WebDriverManager.chromedriver().setup();
		try {
			driver = new ChromeDriver(options); // Launch Chrome browser with specified options
			// Print the title of the page
			devTools = driver.getDevTools();
			devTools.createSession();
			// send commands to CDP --> CDP methods will invoke and get access to chrome dev
			// https://chromedevtools.github.io/devtools-protocol/tot/Emulation/
			// devTools.send(Emulation.setDeviceMetricsOverride(820, 1180, 35, true, null,
			// null, null, null, null, null, null, null, null));
			devTools.send(Emulation.setDeviceMetricsOverride(820, 1180, 35, true, Optional.empty(), Optional.empty(),
					Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty(),
					Optional.empty(), Optional.empty(), Optional.empty()));
		} finally {
			if (driver != null) {
				// driver.quit(); //Close the browser to avoid leftover processes
			}
		}

	}

}
