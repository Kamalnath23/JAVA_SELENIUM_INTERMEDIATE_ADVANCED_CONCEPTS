package Kamal.JavaSelenium.Chapter7_Miscellaneous;

import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.Proxy;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.BeforeTest;

public class Lesson3_DeletingCookies {
	WebDriver driver;

	@Test
	public void testScreenshot() {
		TakesScreenshot screenshot = (TakesScreenshot) driver; // Cast the WebDriver to TakesScreenshot
		File srcFile = screenshot.getScreenshotAs(OutputType.FILE); // Capture the screenshot and store it as a file
		System.out.println("Screenshot captured successfully: " + srcFile.getAbsolutePath()); // Print the path of the captured screenshot
		try {
			FileUtils.copyFile(srcFile, new File("D:\\IT Skill Up Zone - Practicals\\Test Screenshot\\ss.png"));
			// Copy the screenshot file to a desired location with a specific name
		} catch (IOException e) {
			// TODO Auto-generated catch block
			System.out.println("Failed to save the screenshot: " + e.getMessage()); // Print an error message if saving the screenshot fails
			e.printStackTrace();
		} // Save the screenshot to a desired location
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
		options.setAcceptInsecureCerts(true); //code of the class
		// Setup the correct chromedriver binary using WebDriverManager
		WebDriverManager.chromedriver().setup();
		try {
			driver = new ChromeDriver(options); // Launch Chrome browser with specified options
			driver.manage().deleteAllCookies(); // Delete all cookies to start with a clean session
			//driver.manage().deleteCookieNamed("KamaL");
			//note: If you want to delete a specific cookie, you can use the deleteCookieNamed() method and provide the name of the cookie you want to delete. For example, if you have a cookie named "KamaL", you can delete it using driver.manage().deleteCookieNamed("KamaL");. This will remove only the specified cookie from the browser's cookie store, while keeping all other cookies intact.
			//note: If you're logged in into a page at web browser and cleared the all cookies or login cookie, then the session will be logged off. This is also one of the test scenario. 
			driver.get("https://google.com/"); // Open RSA website
			Thread.sleep(4000);// Open RSA website
			System.out.println("Title of the page: " + driver.getTitle()); // Print the title of the page
		} finally {
			if (driver != null) {
				// driver.quit(); //Close the browser to avoid leftover processes
			}
		}
	}

}
