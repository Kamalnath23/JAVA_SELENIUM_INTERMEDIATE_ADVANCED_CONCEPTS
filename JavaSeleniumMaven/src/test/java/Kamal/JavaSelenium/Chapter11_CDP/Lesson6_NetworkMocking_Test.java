package Kamal.JavaSelenium.Chapter11_CDP;

import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

import java.util.HashMap;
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
import org.openqa.selenium.devtools.v145.network.Network;
import org.openqa.selenium.devtools.v145.network.model.Request;
import org.openqa.selenium.devtools.v145.network.model.Response;
import org.testng.annotations.BeforeTest;
//import org.seleniumhq.selenium:selenium-devtools-v145:4.35.0;

public class Lesson6_NetworkMocking_Test {
	ChromeDriver driver;
	DevTools devTools;

	@Test
	public void SeeGeoLocationTextTest() throws InterruptedException {
		System.out.println("Before web page load");
		driver.get("https://www.rahulshettyacademy.com/angularAppdemo/");
		Thread.sleep(4000);
		System.out.println(driver.getTitle());
		System.out.println("After web page load");
		WebElement lib_button = driver.findElement(By.xpath("//button[@class=\"btn btn-primary\"]"));		
		System.out.println("Before button click");
		lib_button.click();
		System.out.println("After button click");
		Thread.sleep(4000);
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
		//WebDriverManager.chromedriver().setup();
		try {
			driver = new ChromeDriver(options); // Launch Chrome browser with specified options
			devTools = driver.getDevTools();
			devTools.createSession();
			devTools.send(Fetch.enable(Optional.empty(), Optional.empty()));

			devTools.addListener(Fetch.requestPaused(), request -> {
				if (request.getRequest().getUrl().contains("shetty")) {
					String newURL = request.getRequest().getUrl().replace("=shetty", "=BadGuy");
					System.out.println(newURL);

					devTools.send(Fetch.continueRequest(request.getRequestId(), Optional.of(newURL),
							Optional.of(request.getRequest().getMethod()), Optional.empty(), Optional.empty(),
							java.util.Optional.empty()));
				} else {
					devTools.send(Fetch.continueRequest(request.getRequestId(), Optional.of(request.getRequest().getUrl()),
							Optional.of(request.getRequest().getMethod()), Optional.empty(), Optional.empty(),
							java.util.Optional.empty()));
				}

			});

		} finally {
			if (driver != null) {
				// driver.quit(); //Close the browser to avoid leftover processes
			}
		}

	}

}
