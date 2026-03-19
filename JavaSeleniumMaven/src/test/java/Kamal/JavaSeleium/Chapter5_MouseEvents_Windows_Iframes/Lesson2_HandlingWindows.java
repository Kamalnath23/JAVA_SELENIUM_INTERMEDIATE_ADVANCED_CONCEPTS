package Kamal.JavaSeleium.Chapter5_MouseEvents_Windows_Iframes;

import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.BeforeMethod;

public class Lesson2_HandlingWindows {
	WebDriver driver;
  @Test
  public void f() {
	  driver.findElement(By.cssSelector(".blinkingText")).click();
	  Set<String> windows = driver.getWindowHandles(); //[parentid,childid,subchildId]
	  Iterator<String>it = windows.iterator();
	  String parentId = it.next();
	  String childId = it.next();
	  System.out.println("Parent Id: "+parentId);
	  System.out.println("Child Id: "+childId);
	  driver.switchTo().window(childId);
	  System.out.println(driver.findElement(By.cssSelector(".im-para.red")).getText());
	  driver.findElement(By.cssSelector(".im-para.red")).getText();
	  String emailId= driver.findElement(By.cssSelector(".im-para.red")).getText().split("at")[1].trim().split(" ")[0];
	  driver.switchTo().window(parentId);
	  driver.findElement(By.id("username")).sendKeys(emailId);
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
			driver.get("https://rahulshettyacademy.com/loginpagePractise/#");
			Thread.sleep(4000);// Open RSA website
			System.out.println("Title of the page: " + driver.getTitle()); // Print the title of the page
		} finally {
			if (driver != null) {
				// driver.quit(); //Close the browser to avoid leftover processes
			}
		}
  }

}
