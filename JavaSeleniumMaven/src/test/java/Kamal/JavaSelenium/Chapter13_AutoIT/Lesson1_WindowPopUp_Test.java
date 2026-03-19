package Kamal.JavaSelenium.Chapter13_AutoIT;

import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.BeforeTest;

public class Lesson1_WindowPopUp_Test {
	ChromeDriver driver;
  @Test
  public void testWindowPopUp() {
	  driver.get("http://admin:admin@the-internet.herokuapp.com/"); // Navigate to the 
	  //website with basic authentication credentials in the URL
	  driver.findElement(By.linkText("Basic Auth")).click(); // Click on the "Basic Auth" link to trigger the authentication pop-up
  }
  @BeforeTest
  public void beforeTest() {
	  ChromeOptions options = new ChromeOptions();	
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
		} finally {
			if (driver != null) {
				// driver.quit(); //Close the browser to avoid leftover processes
			}
		}
  }

}
