package Kamal.JavaSeleniumBasics.Chapter3_SeleniumLocators;

import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import org.testng.annotations.BeforeTest;

public class Lesson9_SeleniumLocators_CheckBox2 {
	WebDriver driver;
	@Test
	public void  Checkbox_Test() throws InterruptedException {
		driver.findElement(By.id("checkBoxOption1")).click();
		driver.findElement(By.id("checkBoxOption2")).click();
		driver.findElement(By.id("checkBoxOption3")).click();
		Assert.assertTrue(driver.findElement(By.id("checkBoxOption1")).isSelected());
		Assert.assertTrue(driver.findElement(By.id("checkBoxOption2")).isSelected());
		Assert.assertTrue(driver.findElement(By.id("checkBoxOption3")).isSelected());
		Thread.sleep(2000);
		driver.findElement(By.id("checkBoxOption1")).click();
		driver.findElement(By.id("checkBoxOption2")).click();
		driver.findElement(By.id("checkBoxOption3")).click();
		Assert.assertFalse(driver.findElement(By.id("checkBoxOption1")).isSelected());
		Assert.assertFalse(driver.findElement(By.id("checkBoxOption2")).isSelected());
		Assert.assertFalse(driver.findElement(By.id("checkBoxOption3")).isSelected());
		
		System.out.println("All checkboxes are checked and unchecked successfully.");
		System.out.println(driver.findElements(By.xpath("//label/input[@type='checkbox']")).size());
		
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

		// Setup the correct chromedriver binary using WebDriverManager
		WebDriverManager.chromedriver().setup();
		try {
			driver = new ChromeDriver(options); // Launch Chrome browser with specified options
			driver.get("https://rahulshettyacademy.com/AutomationPractice");
			Thread.sleep(4000);// Open spice jet website
			System.out.println("Title of the page: " + driver.getTitle()); // Print the title of the page
		} finally {
			if (driver != null) {
				// driver.quit(); //Close the browser to avoid leftover processes
			}
		}
	}

}
