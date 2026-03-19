package Kamal.JavaSelenium.Chapter7_Miscellaneous;

import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Proxy;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.BeforeTest;

public class Lesson2_ChromeOptionsAndProxy {
	WebDriver driver;

	@Test
	public void test() {
		System.out.println(driver.getTitle());
	}

	@BeforeTest
	public void beforeTest() throws InterruptedException {
		ChromeOptions options = new ChromeOptions();
		//set proxy
		Proxy proxy = new Proxy();
		proxy.setHttpProxy("ipaddress:4444");
		options.setCapability("proxy", proxy);
		//set download path directory
		Map<String, Object> prefs = new HashMap<String, Object>();
		prefs.put("download.default_directory", "/directory/path");
		options.setExperimentalOption("prefs", prefs);
		
		options.addArguments("--remote-allow-origins=*"); // Required for Chrome version 111 and above. Also for
		// selenium 4.25+
		options.addArguments("start-maximized"); // To maximize the browser window
		options.addArguments("--disable-gpu"); // applicable to Windows OS only // disable GPU acceleration
		options.addArguments("--no-sandbox"); // Bypass OS security model, required for running as root in Docker
		options.addArguments("--disable-dev-shm-usage"); // overcome limited resource problems in Docker
		options.setAcceptInsecureCerts(true); //code of the class
		// Setup the correct chromedriver binary using WebDriverManager
		WebDriverManager.chromedriver().setup();
		try {
			driver = new ChromeDriver(options); // Launch Chrome browser with specified options
			driver.get("https://expired.badssl.com/"); // Open RSA website
			Thread.sleep(4000);// Open RSA website
			System.out.println("Title of the page: " + driver.getTitle()); // Print the title of the page
		} finally {
			if (driver != null) {
				// driver.quit(); //Close the browser to avoid leftover processes
			}
		}
	}

}
