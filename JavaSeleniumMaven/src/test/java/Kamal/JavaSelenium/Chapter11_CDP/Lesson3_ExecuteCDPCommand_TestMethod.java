package Kamal.JavaSelenium.Chapter11_CDP;

import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

import java.time.Duration;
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
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.BeforeTest;
//import org.seleniumhq.selenium:selenium-devtools-v145:4.35.0;

public class Lesson3_ExecuteCDPCommand_TestMethod {
	ChromeDriver driver;
	DevTools devTools;

	@Test
	public void mobileEmulatorTest() throws InterruptedException {
		long startTime = System.currentTimeMillis();
		driver.get("https://www.rahulshettyacademy.com/angularAppdemo/");
		Thread.sleep(4000);
		System.out.println("Title of the page: " + driver.getTitle());
		WebElement togglerIcon = driver.findElement(By.cssSelector(".navbar-toggler-icon"));
		togglerIcon.click();

		Thread.sleep(2200);
		WebElement lib = driver.findElement(By.linkText("Library"));
		lib.click();
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//tr/td[contains(text(), 'LSA')]")));
		long endtTime = System.currentTimeMillis();
		long totalTime = endtTime - startTime;
		System.out.println("Time taken to execute the test " + getClass().getName() + " is " + totalTime);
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
			//devTools.createSession();
			Map deviceMetrics= new HashMap();
			deviceMetrics.put("width", 600);
			deviceMetrics.put("height", 1000);
			deviceMetrics.put("deviceScaleFactor", 50);
			deviceMetrics.put("mobile", true);
			
			driver.executeCdpCommand("Emulation.setDeviceMetricsOverride", deviceMetrics);

		} finally {
			if (driver != null) {
				// driver.quit(); //Close the browser to avoid leftover processes
			}
		}

	}

}
