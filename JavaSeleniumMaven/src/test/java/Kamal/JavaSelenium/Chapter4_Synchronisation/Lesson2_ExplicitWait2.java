package Kamal.JavaSelenium.Chapter4_Synchronisation;

import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.BeforeTest;

public class Lesson2_ExplicitWait2 {
	public String userName= "rahulshettyacademy";
	public String password= "Learning@830$3mK2";
	WebDriver driver;
	
	@Test
	public void SyncTestInLoginPage() throws InterruptedException {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		driver.findElement(By.id("username")).sendKeys(userName);
		driver.findElement(By.id("password")).sendKeys(password);
		driver.findElement(By.xpath("//input[@type='radio'][@id='usertype']/preceding-sibling::span[contains(text(),'User')]")).click();
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[@id='okayBtn']")));
		String msg = driver.findElement(By.xpath("//div[@class='modal-body']/p")).getText();
		System.out.println("Modal message: " + msg);
		driver.findElement(By.xpath("//button[@id='okayBtn']")).click();
		
		Select s = new Select (driver.findElement(By.xpath("//select[@class='form-control']")));
		s.selectByValue("consult");
		driver.findElement(By.xpath("//span/input[@id='terms']")).click();
		driver.findElement(By.xpath("//input[@id='signInBtn']")).click();
		wait.until(ExpectedConditions.urlContains("https://rahulshettyacademy.com/angularpractice/shop"));
		wait.until(ExpectedConditions.elementToBeClickable(driver.findElement(By.xpath("//div/a[@class='navbar-brand']"))));	
		List<WebElement> products=driver.findElements(By.xpath("//app-card"));
		System.out.println("Number of products displayed: " + products.size());
		List<WebElement> AvailableproductName=driver.findElements(By.xpath("//app-card/div/div/h4/a"));
		System.out.println(AvailableproductName);
		String[]productName = {"iphone X","Blackberry","Samsung Note 8", "Nokia Edge"};
		for(int i=0;i<AvailableproductName.size();i++) {
			String prodName=AvailableproductName.get(i).getText();
			for(int j=0;j<productName.length;j++) {
				if(prodName.equals(productName[j])) {
					driver.findElements(By.xpath("//app-card/div/div/button")).get(i).click();
				}
			}
		}
		driver.findElement(By.xpath("//a[@class='nav-link btn btn-primary']")).click();
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[contains(text(),'Checkout')]")));
		driver.findElement(By.xpath("//button[contains(text(),'Checkout')]")).click();
		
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
			driver.get("https://rahulshettyacademy.com/loginpagePractise/");
			Thread.sleep(4000);// Open RSA website
			System.out.println("Title of the page: " + driver.getTitle()); // Print the title of the page
		} finally {
			if (driver != null) {
				// driver.quit(); //Close the browser to avoid leftover processes
			}
		}
	}

}
