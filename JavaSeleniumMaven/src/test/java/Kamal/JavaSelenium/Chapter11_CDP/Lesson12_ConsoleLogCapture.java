package Kamal.JavaSelenium.Chapter11_CDP;

import org.testng.annotations.Test;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.devtools.v145.log.model.LogEntry;
import org.openqa.selenium.logging.LogEntries;
import org.openqa.selenium.logging.LogType;
import org.testng.annotations.BeforeTest;

public class Lesson12_ConsoleLogCapture {
	WebDriver driver;

	@Test
	public void testConsoleLogCapture() {
		WebElement Browser_Product = driver.findElement(By.xpath("//a[@class=\"btn btn-lg btn-success\"]"));
		Browser_Product.click();
		WebElement Selenium = driver.findElement(By.linkText("Selenium"));
		Selenium.click();
		WebElement addToCart = driver.findElement(By.cssSelector("button.add-to-cart"));
		addToCart.click();
		WebElement cart = driver.findElement(By.xpath("//a[@routerlink=\"/cart\"]"));
		cart.click();
		WebElement RenameQuantityTextBox = driver.findElement(By.cssSelector("input#exampleInputEmail1"));
		RenameQuantityTextBox.clear();
		RenameQuantityTextBox.sendKeys("2");

		LogEntries entry = driver.manage().logs().get(LogType.BROWSER); // get log entries object
		List<org.openqa.selenium.logging.LogEntry> logs = entry.getAll(); // log entry object -get all method on list

		// Iterating through the list and printing each log msg
		for (org.openqa.selenium.logging.LogEntry e : logs) {
			String msg = e.getMessage(); // log4j
			System.out.println(msg);
		}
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
		driver = new ChromeDriver(options); // Launch Chrome browser with specified options
		driver.get("https://www.rahulshettyacademy.com/angularAppdemo/");
		try {
			Thread.sleep(4000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		System.out.println("Title of the page: " + driver.getTitle());
	}

}
