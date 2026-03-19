package Kamal.JavaSeleium.Chapter5_MouseEvents_Windows_Iframes;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Lesson1_ActionsInSelenium {
	WebDriver driver;
  @Test
  public void TestUsingActionClass() {
	  WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	  driver.get("https://jqueryui.com/droppable/");

      // Switch to iframe
      driver.switchTo().frame(0);

      WebElement source = driver.findElement(By.id("draggable"));
      WebElement target = driver.findElement(By.id("droppable"));
      wait.until(ExpectedConditions.visibilityOf(source));
      Actions actions = new Actions(driver);
      actions.clickAndHold(source)
             .moveToElement(target)
             .release()
             .perform();

      //driver.quit();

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
			driver.get("https://jqueryui.com/droppable/");
			Thread.sleep(4000);// Open RSA website
			System.out.println("Title of the page: " + driver.getTitle()); // Print the title of the page
		} finally {
			if (driver != null) {
				// driver.quit(); //Close the browser to avoid leftover processes
			}
		}
  }
  
}
