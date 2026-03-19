
package Kamal.JavaSelenium.Chapter9_ExcelDataDrivenTest;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class Lesson5_DataDrivenFromExcel_And_DataProvider {

	@Test(dataProvider = "driveTest")
	public void testCaseData(String greeting, String communication, String id) {
		System.out.println("ID NO:" + id + " saying " + greeting + " " + communication + ".");
	}

	@DataProvider(name = "driveTest")
	public Object[][] getData() throws IOException {
		String projectPath = System.getProperty("user.dir");
		String filePath1 = projectPath + File.separator + "TestData.xlsx";

		try (FileInputStream fis = new FileInputStream(filePath1);
			 XSSFWorkbook workbook = new XSSFWorkbook(fis)) {
			XSSFSheet sheet = workbook.getSheetAt(0);
			int rowCount = sheet.getPhysicalNumberOfRows();
			XSSFRow headerRow = sheet.getRow(0);
			int colCount = headerRow.getLastCellNum();

			Object[][] dp = new Object[rowCount - 1][colCount];
			DataFormatter formatter = new DataFormatter();

			for (int i = 0; i < rowCount - 1; i++) {
				XSSFRow currentRow = sheet.getRow(1 + i); // skip header
				for (int j = 0; j < colCount; j++) {
					if (currentRow == null) {
						dp[i][j] = "";
					} else {
						dp[i][j] = formatter.formatCellValue(currentRow.getCell(j));
					}
				}
			}
			return dp;
		}
	}
}
