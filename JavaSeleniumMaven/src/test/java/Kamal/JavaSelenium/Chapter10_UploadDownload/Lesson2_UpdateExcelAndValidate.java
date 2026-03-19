package Kamal.JavaSelenium.Chapter10_UploadDownload;

import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.time.Duration;

import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.BeforeTest;

public class Lesson2_UpdateExcelAndValidate {
	WebDriver driver;
  @Test
  public void testUpdateExcelAndValidate() {
	  WebElement upload = driver.findElement(By.xpath("//input[@type='file']"));
	  String projectPath = System.getProperty("user.dir");
	  String filePath1 = projectPath + File.separator + "download.xlsx";
	  updateExcelFile(filePath1, "Sheet1", 2, 3, "420"); // Update the Excel file with new data
	  
	  upload.sendKeys(filePath1); 
	  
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
	  Assert.assertEquals(actualPrice, "420", "Price for Apple is not updated correctly in the table.");
  }
  
  private static void updateExcelFile(String filePath, String sheetName, int rowNum, int cellNum, String newValue) {
	  // Implement the logic to update the Excel file using Apache POI or similar library
	  // For example, you can read the existing file, modify the necessary cells, and save it back
	  FileInputStream fileInputStream = null;
	  FileOutputStream fileOutputStream = null;
	  XSSFWorkbook workbook = null;
	  XSSFSheet sheet = null;
	  try {
		fileInputStream = new FileInputStream(filePath);
	  } catch (FileNotFoundException e) {
		// TODO Auto-generated catch block
		  System.out.println("Excel file not found at the specified path: " + filePath);
		e.printStackTrace();
	  }
	  
	  try {
		workbook = new XSSFWorkbook(fileInputStream);
	} catch (IOException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
	  
	  sheet = workbook.getSheet(sheetName); 
	  if (sheet.getRow(rowNum) == null) {
		  sheet.createRow(rowNum);
	  }
	  if (sheet.getRow(rowNum).getCell(cellNum) == null) {
		  sheet.getRow(rowNum).createCell(cellNum);
	  }
	  sheet.getRow(rowNum).getCell(cellNum).setCellValue(newValue);
	  
	  try {
		fileOutputStream = new FileOutputStream(filePath);
	} catch (FileNotFoundException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
	  try {
		workbook.write(fileOutputStream);
	} catch (IOException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
	  try {
		workbook.close();
	} catch (IOException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
	  try {
		fileInputStream.close();
	} catch (IOException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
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
