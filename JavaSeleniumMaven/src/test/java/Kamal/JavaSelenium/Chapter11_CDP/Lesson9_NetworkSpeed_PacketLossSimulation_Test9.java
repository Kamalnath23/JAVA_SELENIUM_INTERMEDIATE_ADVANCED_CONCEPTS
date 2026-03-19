package Kamal.JavaSelenium.Chapter11_CDP;

import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

import java.time.Duration;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.devtools.DevTools;
import org.openqa.selenium.devtools.v139.emulation.Emulation;
import org.openqa.selenium.devtools.v145.fetch.Fetch;
import org.openqa.selenium.devtools.v145.fetch.model.RequestPattern;
import org.openqa.selenium.devtools.v145.network.Network;
import org.openqa.selenium.devtools.v145.network.model.BlockPattern;
import org.openqa.selenium.devtools.v145.network.model.ConnectionType;
import org.openqa.selenium.devtools.v145.network.model.ErrorReason;
import org.openqa.selenium.devtools.v145.network.model.InterceptionStage;
import org.openqa.selenium.devtools.v145.network.model.Request;
import org.openqa.selenium.devtools.v145.network.model.ResourceType;
import org.openqa.selenium.devtools.v145.network.model.Response;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.BeforeTest;
import com.google.common.collect.ImmutableList;
//import org.seleniumhq.selenium:selenium-devtools-v145:4.35.0;

public class Lesson9_NetworkSpeed_PacketLossSimulation_Test9 {
	ChromeDriver driver;
	DevTools devTools;

	@Test
	public void SeeGeoLocationTextTest() throws InterruptedException {
		long startTime = System.currentTimeMillis();
		driver.get("https://www.rahulshettyacademy.com/angularAppdemo/");

		WebElement lib_button = driver.findElement(By.xpath("//button[@class=\"btn btn-primary\"]"));
		lib_button.click();
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(35));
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
		// options.addArguments("--incognito");
		// Setup the correct chromedriver binary using WebDriverManager
		// WebDriverManager.chromedriver().setup();
		try {
			driver = new ChromeDriver(options); // Launch Chrome browser with specified options
			devTools = driver.getDevTools();

			Map<String, Object> networkConditions = new HashMap<>();

			networkConditions.put("offline", false);
			networkConditions.put("latency", 100); // ms delay
			networkConditions.put("downloadThroughput", 500000); // bytes per second
			networkConditions.put("uploadThroughput", 500000); // bytes per second
			networkConditions.put("packetLoss", 5); 
			driver.executeCdpCommand("Network.enable", new HashMap<>());
			driver.executeCdpCommand("Network.emulateNetworkConditions", networkConditions);

		} finally {
			if (driver != null) {
				// driver.quit(); //Close the browser to avoid leftover processes
			}
		}

	}

}
