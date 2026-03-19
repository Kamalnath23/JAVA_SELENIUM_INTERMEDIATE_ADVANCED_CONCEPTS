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

public class Lesson10_SeleniumLocators_FillingForm {
	WebDriver driver;
	@Test
	public void UITest() throws InterruptedException {
		driver.findElement(By.xpath("//div/input[@type='text'][@name='name']")).click();
		driver.findElement(By.xpath("//div/input[@type='text'][@name='name']")).sendKeys("Kamal");
		Thread.sleep(2000);
		driver.findElement(By.xpath("//div/input[@type='text'][@name='email']")).click();
		driver.findElement(By.xpath("//div/input[@type='text'][@name='email']")).sendKeys("kamalnath121998@gmail.com");
		driver.findElement(By.xpath("//div/input[@type='password'][@id='exampleInputPassword1']")).click();
		driver.findElement(By.xpath("//div/input[@type='password'][@id='exampleInputPassword1']")).sendKeys("Pasword123");
		driver.findElement(By.xpath("//div/input[@type='checkbox'][@id='exampleCheck1']")).click();
		Assert.assertTrue(driver.findElement(By.xpath("//div/input[@type='checkbox'][@id='exampleCheck1']")).isSelected());
		
		Select s = new Select(driver.findElement(By.id("exampleFormControlSelect1")));
		s.selectByContainsVisibleText("Male");
		
		driver.findElement(By.xpath("//input[@id='inlineRadio2']")).click();
		Assert.assertTrue(driver.findElement(By.xpath("//input[@id='inlineRadio2']")).isSelected());
		Assert.assertFalse(driver.findElement(By.xpath("//input[@id='inlineRadio3']")).isEnabled());
		
		driver.findElement(By.xpath("//input[@type='date']")).click();
		driver.findElement(By.xpath("//input[@type='date']")).sendKeys("23-12-1998");
		driver.findElement(By.xpath("//input[@type='submit']")).click();
		Thread.sleep(2000);
		String alertText = driver.findElement(By.xpath("//div/div[@class='alert alert-success alert-dismissible']/a")).getText();
		System.out.println("Alert Text: "+alertText);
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
			driver.get("https://rahulshettyacademy.com/angularpractice/");
			Thread.sleep(4000);// Open spice jet website
			System.out.println("Title of the page: " + driver.getTitle()); // Print the title of the page
		} finally {
			if (driver != null) {
				// driver.quit(); //Close the browser to avoid leftover processes
			}
		}
	}

}
