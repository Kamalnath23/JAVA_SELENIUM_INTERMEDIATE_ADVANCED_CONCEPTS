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
import org.testng.annotations.BeforeTest;
//import org.seleniumhq.selenium:selenium-devtools-v145:4.35.0;

public class Lesson4_SeeGeoLocation_Test {
	ChromeDriver driver;
	DevTools devTools;

	@Test
	public void SeeGeoLocationTextTest() throws InterruptedException {
		driver.get("https://browserleaks.com/geo");
		Thread.sleep(4000);
		WebElement Location = driver.findElement(By.xpath("//span[@class='flag-text wball']"));
		System.out.println("Location: " + Location.getText());
		/*
		driver.get("http://google.com");
		driver.findElement(By.name("q")).sendKeys("netflix",Keys.ENTER);
		Thread.sleep(30000);
		driver.findElements(By.cssSelector(".LC20lb")).get(0).click();
		String title =driver.findElement(By.xpath("//h1")).getText();
		System.out.println(title);
		*/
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
			// Print the title of the page
			devTools = driver.getDevTools();
			devTools.createSession();
			Map<String,Object>coordinates = new HashMap<String,Object>();
			//40 3
			coordinates.put("latitude", 40);
			coordinates.put("longitude", 3);
			coordinates.put("accuracy", 1);
			driver.executeCdpCommand("Emulation.setGeolocationOverride", coordinates);
		} finally {
			if (driver != null) {
				// driver.quit(); //Close the browser to avoid leftover processes
			}
		}

	}

}
