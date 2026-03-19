package Kamal.JavaSelenium.Chapter13_AutoIT;

import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.BeforeTest;

public class Lesson2_Auto_IT_FileUpload {
	ChromeDriver driver;
  @Test
  public void f() throws InterruptedException, IOException {
 driver.get("https://smallpdf.com/word-to-pdf"); 
	  WebElement chooseFiles = driver.findElement(By.cssSelector("button.l3tlg0-0"));
	  chooseFiles.click();
	  Thread.sleep(7000);
	  //java part
	  // "D:\IT Skill Up Zone - Practicals\AutoIT\fileupload.exe"
	  Runtime.getRuntime().exec("D:\\IT Skill Up Zone - Practicals\\AutoIT\\fileupload.exe");
	  WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(30));
	  wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[text()='Done']")));
		WebElement gotIt= driver.findElement(By.xpath("//*[text()='Done']"));
		gotIt.click();

	 
	 // wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("(//div[@class='r5zwp6-2 gMrRSQ'][@aria-hidden=\"false\"]/div[@class='r5zwp6-0'])[1]")));
	  //Thread.sleep(7000);
	  
	  WebElement download= driver.findElement(By.xpath("*//button[@type='submit']/div[@class='r5zwp6-1 fcIzAX']"));
	  download.click();
	  Thread.sleep(3000);
	   //THIS METHOD ONLY WORKS FOR LOCAL SYSTEM NOT A JENKINS/OTHERS SYSTEM 
	  File f=new File("C:\\Users\\Kamalnath\\Downloads\\test.pdf");
	  if(f.exists()) {
		  System.out.println("file found");
	  }else {
		  System.out.println("file not found");
	  }
  
 // Runtime.getRuntime().exec("D:\\IT Skill Up Zone - Practicals\\AutoIT\fileupload.exe");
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
		options.setAcceptInsecureCerts(true); //code of the class
		// Setup the correct chromedriver binary using WebDriverManager
		WebDriverManager.chromedriver().setup();
		try {
			driver = new ChromeDriver(options); // Launch Chrome browser with specified options
		} finally {
			if (driver != null) {
				// driver.quit(); //Close the browser to avoid leftover processes
			}
		}
  }

}
