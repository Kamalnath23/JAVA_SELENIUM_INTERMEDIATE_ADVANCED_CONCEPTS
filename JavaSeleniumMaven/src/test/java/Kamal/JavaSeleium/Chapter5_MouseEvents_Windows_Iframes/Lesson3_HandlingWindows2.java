package Kamal.JavaSeleium.Chapter5_MouseEvents_Windows_Iframes;

import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

import java.time.Duration;
import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.BeforeMethod;

public class Lesson3_HandlingWindows2 {
	WebDriver driver;
	@Test
	public void f() {
		//1. Select anyone checkbox
		//2. Grab the label of the checkbox
		//3. Select an option from dropdown //do not hardcode
		//4. Enter the label name in the editbox
		//5. Click on alert and verify the label name is present in the text of the alert
		
		driver.findElement(By.id("checkBoxOption3")).click(); // Click on the first check box
		String label = driver.findElement(By.id("checkBoxOption3")).getAttribute("value");
		System.out.println("Label of the third check box: " + label); // Print the label of the third check box
		driver.findElement(By.xpath("//input[@placeholder='Enter Your Name']")).sendKeys(label);// Get the label of the first check box
		driver.findElement(By.id("alertbtn")).click(); // Click on the alert button
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.alertIsPresent()); // Wait until the alert is present
		Alert alert = driver.switchTo().alert();
		try {
			Thread.sleep(4000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}// Switch to the alert
		if(alert.getText().contains(label)) {
			System.out.println("Alert text contains the label: " + label); // Print a message if the alert text contains the label
		} else {
			System.out.println("Alert text does not contain the label: " + label); // Print a message if the alert text does not contain the label
		}; // Verify that the label is present in the alert text
		System.out.println("Alert text: " + alert.getText()); // Print the text of
		alert.accept(); // Accept the alert
		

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
			driver.get("http://qaclickacademy.com/practice.php");
			Thread.sleep(4000);// Open RSA website
			System.out.println("Title of the page: " + driver.getTitle()); // Print the title of the page
		} finally {
			if (driver != null) {
				// driver.quit(); //Close the browser to avoid leftover processes
			}
		}
	}

}
