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

public class Lesson2 {
	WebDriver driver;

	@Test
	public void test() {
		JavascriptExecutor js =(JavascriptExecutor) driver;
		WebElement element = driver.findElement(By.xpath("//div/fieldset/legend[contains(text(),'Web Table Example')]"));
		js.executeScript("arguments[0].scrollIntoView(false);" , element );
		try {
			Thread.sleep(3000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		js.executeScript("arguments[0].scrollIntoView(true);" , element );
		try {
			Thread.sleep(3000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		int numberOfRows = driver.findElements(By.xpath("//table[@id='product'][@name='courses']/tbody/tr")).size();
		System.out.println("Number of rows in the table: " + numberOfRows);
		
		int numberOfCols = driver.findElements(By.xpath("//table[@id='product'][@name='courses']/tbody/tr/th")).size();
		System.out.println("Number of columns in the table: " + numberOfCols);
		System.out.println("Printing the values of the 3rd row:");
		for(int i=1; i<= driver.findElements(By.xpath("(//table[@id='product'][@name='courses']/tbody/tr)[3]")).size(); i++) {
			System.out.println(driver.findElements(By.xpath("(//table[@id='product'][@name='courses']/tbody/tr)[3]/td")).get(i).getText());
		}
		
		for(int i=2; i<=numberOfRows; i++) {
			for(int j=1; j<=numberOfCols; j++) {
				String cellValue = driver.findElement(By.xpath("(//table[@id='product'][@name='courses']/tbody/tr)["+i+"]/td["+j+"]")).getText();
				System.out.print(cellValue + "  ");
			}
			System.out.println();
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
