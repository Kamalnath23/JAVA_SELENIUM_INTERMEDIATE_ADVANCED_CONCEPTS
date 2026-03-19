package Kamal.JavaSelenium.Chapter7_Miscellaneous;

import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

import java.io.File;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.net.URLConnection;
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

public class Lesson5_BrokenURL_OpneConnection {
	WebDriver driver;

	@Test
	public void testBrokenURL() {
		String url = driver.findElement(By.cssSelector("a[href*='soapui']")).getAttribute("href"); // Get the href attribute of the link containing "REST API"
		System.out.println("URL found: " + url); // Print the URL found in the href attribute
		try {
			HttpURLConnection connection = (HttpURLConnection) new URI(url).toURL().openConnection(); // Open a connection to the URL and cast it to HttpURLConnection
			connection.setRequestMethod("HEAD"); // Set the request method to HEAD to check the response code without downloading the content
			connection.connect(); // Establish the connection
			int responseCode = connection.getResponseCode(); // Get the response code from the connection
			System.out.println("Response code for URL: " + url + " is " + responseCode); // Print the response code for the URL
		} catch (IOException | URISyntaxException e) {
			// TODO Auto-generated catch block
			System.out.println("Failed to open connection: " + e.getMessage()); // Print an error message if opening the connection fails
			e.printStackTrace();
		} // Initialize a URLConnection variable to null
		
		//Broken url
		String brokenUrl = driver.findElement(By.cssSelector("a[href*='brokenlink']")).getAttribute("href");
		System.out.println("Broken URL found: " + brokenUrl); // Print the broken URL found in the href attribute
		try {
			HttpURLConnection connection = (HttpURLConnection) new URI(brokenUrl).toURL().openConnection();
			connection.setRequestMethod("HEAD"); // Set the request method to HEAD to check the response code without downloading the content
			connection.connect(); // Establish the connection
			int responseCode = connection.getResponseCode(); // Get the response code from the connection
			System.out.println("Response code for Broken URL: " + brokenUrl + " is "+ responseCode); // Print the response code for the broken URL
		}catch (IOException | URISyntaxException e) {
			// TODO Auto-generated catch block
			System.out.println("Failed to open connection for Broken URL: " + e.getMessage()); // Print an error message if opening the connection for the broken URL fails
			e.printStackTrace();
		}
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
			driver.get("https://rahulshettyacademy.com/AutomationPractice/"); // Open RSA website
			Thread.sleep(4000);// Open RSA website
			System.out.println("Title of the page: " + driver.getTitle()); // Print the title of the page
		} finally {
			if (driver != null) {
				// driver.quit(); //Close the browser to avoid leftover processes
			}
		}
	}

}
