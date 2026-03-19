package Kamal.JavaSelenium.Chapter10_UploadDownload;

import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

import java.io.File;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.BeforeTest;

public class Lesson1_TestDownloadEditUpload {
	WebDriver driver;
  @Test
  public void testDownloadEditUpload() {
	  // Implement the test steps for downloading, editing, and uploading a file here
	  WebElement upload = driver.findElement(By.xpath("//input[@type='file']"));
	  // For example:
	  // 1. Click on the download link/button to download a file
	  driver.findElement(By.id("downloadButton")).click();
	  driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10)); // Wait for the download to start
	  // 2. Wait for the file to be downloaded (you can use explicit waits or check the file system)
	  // 3. Edit the downloaded file (e.g., using Java's File I/O or a library like Apache POI for Excel files)
	  // 4. Click on the upload link/button to upload the edited file
	  String projectPath = System.getProperty("user.dir");
	  String filePath1 = projectPath + File.separator + "download.xlsx";
	  upload.sendKeys(filePath1); // Provide the path to the edited file
	  // 5. Verify that the upload was successful (e.g., by checking for a success message or the presence of the uploaded file)
	  By successMessageLocator = By.xpath("//div[contains(@class,'Toastify__toast-body')]");
	  WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	 wait.until(ExpectedConditions.visibilityOfElementLocated(successMessageLocator));
	  //wait.until(driver -> driver.findElement(By.xpath("//div[@class='Toastify__toast-icon']/following-sibling::div")).isDisplayed());
	  //String successMessage = driver.findElement(By.xpath("//div[@class='Toastify']/div/div/div/following-sibling::div")).getText();
	  String successMessage = driver.findElement(successMessageLocator).getText();
	  System.out.println("Upload success message: " + successMessage);
	  Assert.assertTrue(successMessage.contains("Updated Excel Data Successfully"), "Upload was not successful.");
	  System.out.println("Test for downloading, editing, and uploading a file executed successfully.");
	  wait.until(ExpectedConditions.invisibilityOfElementLocated(By.xpath("//div[@class='Toastify__toast-icon']/following-sibling::div")));
	  
	  //Verify excel data shown in the table
	  String fruitName = "Apple";
	  String priceColumn = driver.findElement(By.xpath("//div[text()='Price']")).getAttribute("data-column-id");
	  String actualPrice = driver.findElement(By.xpath("//div[text()='"+fruitName+"']/parent::div/parent::div/div[@id='cell-"+priceColumn+"-undefined']")).getText();
	  Assert.assertEquals(actualPrice, "345", "Price for Apple is not updated correctly in the table.");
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

		// Setup the correct chromedriver binary using WebDriverManager
		WebDriverManager.chromedriver().setup();
		try {
			driver = new ChromeDriver(options); // Launch Chrome browser with specified options
			driver.get("https://rahulshettyacademy.com/upload-download-test/index.html");
			Thread.sleep(4000);// Open RSA website
			System.out.println("Title of the page: " + driver.getTitle()); // Print the title of the page
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} finally {
			if (driver != null) {
				// driver.quit(); //Close the browser to avoid leftover processes
			}
		}
  }

}
