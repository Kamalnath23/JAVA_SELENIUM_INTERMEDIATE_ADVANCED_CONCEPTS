package Kamal.JavaSeleniumBasics.Chapter3_SeleniumLocators;

import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.Assert;
import org.testng.annotations.BeforeTest;

public class Lesson2_SeleniumLocatorsBasics2 {
	WebDriver driver;

	@Test
	public void f() throws InterruptedException {
		String name = "rahul";
		String password = getPassword(driver);
		driver.get("https://rahulshettyacademy.com/locatorspractice/");
		driver.findElement(By.id("inputUsername")).sendKeys(name);
		driver.findElement(By.name("inputPassword")).sendKeys(password);
		driver.findElement(By.className("signInBtn")).click();
		Thread.sleep(2000);
		System.out.println(driver.findElement(By.tagName("p")).getText());
		Assert.assertEquals(driver.findElement(By.tagName("p")).getText(), "You are successfully logged in.");
		Assert.assertEquals(driver.findElement(By.cssSelector("div[class='login-container'] h2")).getText(),"Hello "+name+",");
		driver.findElement(By.xpath("//*[text()='Log Out']")).click();
	}

	private String getPassword(WebDriver driver2) throws InterruptedException {
		driver.get("https://rahulshettyacademy.com/locatorspractice/");
		driver.findElement(By.linkText("Forgot your password?")).click();
		Thread.sleep(1000);
		driver.findElement(By.cssSelector(".reset-pwd-btn")).click();
		String passwordText =driver.findElement(By.cssSelector("form p")).getText();
		//Please use temporary password 'rahulshettyacademy' to Login.
		String[] passwordArray = passwordText.split("'");
		// String[] passwordArray2 = passwordArray[1].split("'");
		// passwordArray2[0]
		String password = passwordArray[1].split("'")[0];
		return password;
		//0th index - Please use temporary password
		//1st index - rahulshettyacademy' to Login.
		//0th index - rahulshettyacademy
		//1st index - to Login.
		
	}

	@BeforeTest
	public void beforeTest() {
		ChromeOptions options = new ChromeOptions();
		options.addArguments("--remote-allow-origins=*"); // Required for Chrome version 111 and above. Also for
															// selenium 4.25+
		options.addArguments("start-maximized"); // To maximize the browser window
		// Remove using an existing user-data-dir (locked by running Chrome) which
		// commonly causes crashes
		// options.addArguments("--user-data-dir=C:/Users/Kamalnath/AppData/Local/Google/Chrome/User
		// Data"); //To use existing Chrome profile

		// Add some stability flags (safe defaults). Uncomment headless if you want
		// headless execution (CI).
		// options.addArguments("--headless=new"); // optional: enable headless mode if
		// running in CI without display
		options.addArguments("--disable-gpu"); // applicable to Windows OS only // disable GPU acceleration
		options.addArguments("--no-sandbox"); // Bypass OS security model, required for running as root in Docker
		options.addArguments("--disable-dev-shm-usage"); // overcome limited resource problems in Docker

		// Setup the correct chromedriver binary using WebDriverManager
		WebDriverManager.chromedriver().setup();

		try {
			driver = new ChromeDriver(options); // Launch Chrome browser with specified options
			driver.get("https://rahulshettyacademy.com/locatorspractice/"); // Open RSA website
			System.out.println("Title of the page: " + driver.getTitle()); // Print the title of the page
		} finally {
			if (driver != null) {
				// driver.quit(); //Close the browser to avoid leftover processes
			}
		}
	}

}
