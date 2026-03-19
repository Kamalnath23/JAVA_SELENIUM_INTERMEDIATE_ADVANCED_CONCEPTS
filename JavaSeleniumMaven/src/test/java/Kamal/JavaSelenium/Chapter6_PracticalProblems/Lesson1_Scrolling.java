package Kamal.JavaSelenium.Chapter6_PracticalProblems;

import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.BeforeTest;

public class Lesson1_Scrolling {
	WebDriver driver;

	@Test
	public void testScroll() {
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(0,500)");
		try {
			Thread.sleep(3000); // Wait for 3 seconds to observe the scroll action
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
		js.executeScript("document.querySelector('.tableFixHead').scrollTop=5000");
		// js.executeScript("arguments[0].scrollIntoView();", WEBELEMENT);
		try {
			Thread.sleep(3000); // Wait for 3 seconds to observe the scroll action
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
		List<WebElement> values = driver.findElements(By.xpath("//div[@class='tableFixHead']/table/tbody/tr/td[4]"));
		int count = values.size();
		int sum = 0;
		for (int i = 0; i < count; i++) {
			System.out.println(values.get(i).getText());
			int v = Integer.parseInt(values.get(i).getText());
			System.out.println(v);

			sum = sum + v;
		}

		System.out.println("Total sum is :" + sum);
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
