package Kamal.JavaSelenium.Chapter10_UploadDownload;

import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.time.Duration;

import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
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

public class Lesson3_UpdateExcelAndValidate2 {
	WebDriver driver;
  @Test
  public void testUpdateExcelAndValidate() {
	  WebElement upload = driver.findElement(By.xpath("//input[@type='file']"));
	  String projectPath = System.getProperty("user.dir");
	  String filePath1 = projectPath + File.separator + "download.xlsx";
	  updateExcelFile(filePath1, "Sheet1", "2", "price", "504"); // Update the Excel file with new data
	  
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
	  Assert.assertEquals(actualPrice, "504", "Price for Apple is not updated correctly in the table.");
  }
  
  private void updateExcelFile(String filePath, String sheetName, String rowName, String colName, String newValue) {
	  // Implement the logic to update the Excel file using Apache POI or similar library
	  // For example, you can read the existing file, modify the necessary cells, and save it back
	  FileInputStream fileInputStream = null;
	  FileOutputStream fileOutputStream = null;
	  XSSFWorkbook workbook = null;
	  XSSFSheet sheet = null;
	  DataFormatter formatter = new DataFormatter();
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
	  
	// Ensure header row exists
	  int headerRowIndex = 0;
	  XSSFRow headerRow = sheet.getRow(headerRowIndex);
	  if (headerRow == null) headerRow = sheet.createRow(headerRowIndex);

	  // Find target column index for colName (create header if missing)
	  int lastCellNum = headerRow.getLastCellNum() == -1 ? 0 : headerRow.getLastCellNum();
	  int targetCol = -1;
	  for (int c = 0; c < lastCellNum; c++) {
	      XSSFCell cell = headerRow.getCell(c);
	      if (cell == null) continue;
	      String hdr = formatter.formatCellValue(cell).trim();
	      if (hdr.equalsIgnoreCase(colName)) {
	          targetCol = c;
	          System.out.println("Found target column '" + colName + "' at index: " + targetCol);
	          break;
	      }
	  }
	  if (targetCol == -1) {
	      targetCol = lastCellNum; // append at end
	      headerRow.createCell(targetCol).setCellValue(colName);
	  }

	  // Find key column for lookup (header "Name" preferred, fallback to 0)
	  int keyCol = -1;
	  for (int c = 0; c < headerRow.getLastCellNum(); c++) {
	      XSSFCell cell = headerRow.getCell(c);
	      if (cell == null) continue;
	      if (formatter.formatCellValue(cell).trim().equalsIgnoreCase("sno")) { //
	          keyCol = c;
	          System.out.println("Found key column 'sno' at index: " + keyCol);
	          break;
	      }
	  }
	  if (keyCol == -1) keyCol = 0; // default key column

	  // Search for row matching rowName
	  int lastRow = sheet.getLastRowNum();
	  int foundRowIdx = -1;
	  for (int r = headerRowIndex + 1; r <= lastRow; r++) {
	      XSSFRow row = sheet.getRow(r);
	      if (row == null) continue;
	      XSSFCell keyCell = row.getCell(keyCol);
	      String val = keyCell == null ? "" : formatter.formatCellValue(keyCell).trim();
	      System.out.println("Checking row " + r + " for key value: '" + val + "'");
	      if (val.equalsIgnoreCase(rowName)) {
	          foundRowIdx = r;
	          System.out.println("Found matching row for '" + rowName + "' at index: " + foundRowIdx);
	          break;
	      }
	  }

	  // If not found, append a new row and set the key column value
	  XSSFRow targetRow;
	  if (foundRowIdx == -1) {
	      targetRow = sheet.createRow(lastRow + 1);
	      System.out.println("No matching row found for '" + rowName + "'. Appending new row at index: " + targetRow.getRowNum());
	      // ensure key cell exists and set rowName
	      XSSFCell newKeyCell = targetRow.createCell(keyCol);
	      newKeyCell.setCellValue(rowName);
	  } else {
	      targetRow = sheet.getRow(foundRowIdx);
	      if (targetRow == null) targetRow = sheet.createRow(foundRowIdx);
	  }

	  // Ensure target cell exists and set value
	  XSSFCell targetCell = targetRow.getCell(targetCol);
	  if (targetCell == null) targetCell = targetRow.createCell(targetCol);
	  
	  targetCell.setCellValue(newValue);
	  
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
