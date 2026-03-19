package Kamal.JavaSeleium.Chapter5_MouseEvents_Windows_Iframes;

import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

import java.time.Duration;
import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.BeforeMethod;

public class Lesson5 {
	WebDriver driver;
	@Test
	public void test() {
		
		WebElement multipleWindowsLink = driver.findElement(By.linkText("Multiple Windows"));
		multipleWindowsLink.click(); // Click on the "Multiple Windows" link

		WebElement clickHereLink = driver.findElement(By.linkText("Click Here"));
		clickHereLink.sendKeys(Keys.CONTROL, Keys.ENTER); // Open the link in a new tab using Ctrl + Enter

		Set<String> windowHandles = driver.getWindowHandles(); // Get all window handles
		Iterator<String> iterator = windowHandles.iterator();

		String parentWindowHandle = iterator.next(); // Get the parent window handle
		String childWindowHandle = iterator.next(); // Get the child window handle

		driver.switchTo().window(childWindowHandle); // Switch to the child window
		System.out.println("Title of the child window: " + driver.getTitle()); // Print the title of the child window
		String childText = driver.findElement(By.xpath("*//h3")).getText();
		System.out.println("Text in the child window: " + childText); // Print the text in the child window
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.titleIs("New Window")); // Wait until the title of the child window is "New Window"
		driver.switchTo().window(parentWindowHandle); // Switch back to the parent window
		System.out.println("Title of the parent window: " + driver.getTitle()); // Print
		String parentText = driver.findElement(By.xpath("*//h3")).getText();
		System.out.println("Text in the parent window: " + parentText); // Print the
	}

	@BeforeMethod
	public void beforeMethod() throws InterruptedException {
		ChromeOptions options = new ChromeOptions();
		options.addArguments("--remote-allow-origins=*"); // Required for Chrome version 111 and above. Also for
		// selenium 4.25+
		options.addArguments("start-maximized"); // To maximize the browser window
		options.addArguments("--disable-gpu"); // applicable to Windows OS only // disable GPU acceleration
		options.addArguments("--no-sandbox"); // Bypass OS security model, required for running as root in Docker
		options.addArguments("--disable-dev-shm-usage"); // overcome limited resource problems in Docker

		// Setup the correct chromedriver binary using WebDriverManager
		WebDriverManager.chromedriver().setup();
		try {
			driver = new ChromeDriver(options); // Launch Chrome browser with specified options
			driver.get("https://the-internet.herokuapp.com/");
			Thread.sleep(4000);// Open RSA website
			System.out.println("Title of the page: " + driver.getTitle()); // Print the title of the page
		} finally {
			if (driver != null) {
				// driver.quit(); //Close the browser to avoid leftover processes
			}
		}
	}

}
