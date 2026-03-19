package Kamal.JavaSelenium.Chapter8_Selenium_4_Features;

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
import java.util.stream.Collectors;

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
import org.testng.Assert;
import org.testng.annotations.BeforeTest;

import static org.openqa.selenium.support.locators.RelativeLocator.with;

public class Lesson1_RelativeLocators {
	WebDriver driver;

	@Test
	public void testJavaStreams() {
		// Name Edit Box
		WebElement nameEditBox = driver.findElement(By.cssSelector("[name='name']"));
		// Label above the name field
		String labelText = driver.findElement(with(By.tagName("label")).above(nameEditBox)).getText();
		System.out.println(labelText);
		// Date of Birth
		WebElement dateOfBirthLabel = driver.findElement(By.cssSelector("[for='dateofBirth']"));
		// Input below DOB label
		driver.findElement(with(By.tagName("input")).below(dateOfBirthLabel)).click();
		// Ice Cream Checkbox
		WebElement iceCreamLabel = driver.findElement(By.xpath("//label[text()='Check me out if you Love IceCreams!']"));
		// Checkbox to the left of label
		driver.findElement(with(By.tagName("input")).toLeftOf(iceCreamLabel)).click();
		// Radio Button
		WebElement rdb = driver.findElement(By.id("inlineRadio1"));
		// Label to the right of radio button
		String radioLabel = driver.findElement(with(By.tagName("label")).toRightOf(rdb)).getText();
		System.out.println(radioLabel);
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
			driver.get("https://rahulshettyacademy.com/angularpractice/"); // Open RSA website
			Thread.sleep(4000);// Open RSA website
			System.out.println("Title of the page: " + driver.getTitle()); // Print the title of the page
		} finally {
			if (driver != null) {
				// driver.quit(); //Close the browser to avoid leftover processes
			}
		}
	}

}
