package Kamal.JavaSelenium.Chapter9_ExcelDataDrivenTest;

import org.testng.annotations.Test;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Iterator;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;


public class Lesson1_TestDataDriven {
  /**
 * @throws IOException
 */
@SuppressWarnings("resource")
@Test
  public void dataDriventest() throws IOException {
	String projectPath = System.getProperty("user.dir");
    String filePath1 = projectPath + File.separator + "TestData.xlsx";
	System.out.println("Project path is: "+projectPath); // D:\IT Skill Up Zone - Practicals\SeleniumJavaIntermediateAdvanced\SeleniumIntermediateAdvancedCourse\JavaSeleniumMaven\TestData.xlsx
	  //FileInputStream file = new FileInputStream("D:\\IT Skill Up Zone - Practicals\\SeleniumJavaIntermediateAdvanced\\SeleniumIntermediateAdvancedCourse\\JavaSeleniumMaven\\TestData.xlsx");
	  FileInputStream file = new FileInputStream(filePath1);
	  //1. Create a workbook by class XSSFWorkbook and pass the file as parameter
	  XSSFWorkbook workbook = new XSSFWorkbook(file);	
	  //2. Get the number of sheets in the workbook by using getNumberOfSheets() method
	  int sheets = workbook.getNumberOfSheets();
	  for(int i=0; i<sheets; i++) {
		  if(workbook.getSheetName(i).equalsIgnoreCase("testData")) {
			  //3. Get the sheet by using getSheetAt() method and pass the index of the sheet as parameter
			  XSSFSheet sheet = workbook.getSheetAt(i);
			  //4. Iterate through the rows of the sheet by using iterator() method
			  Iterator<Row> rows = sheet.iterator();
			  Row firstRow = rows.next();
			 Iterator<Cell> cells = firstRow.cellIterator(); //row is a collection of cells, so we are iterating through the cells of the first row
			 int k=0;
			 int column=0;
			 while(cells.hasNext()) {
				 Cell value = cells.next();
				 if(value.getStringCellValue().equalsIgnoreCase("TestCases")) {
					 //desired column
					 column = k;
					 System.out.println("Column number is: "+column);
				 }
				 k++;
			 }
				/*
				 * int rowCount = workbook.getSheetAt(i).getLastRowNum(); for(int j=0;
				 * j<rowCount; j++) { String data0 =
				 * workbook.getSheetAt(i).getRow(j).getCell(0).getStringCellValue(); String
				 * data1 = workbook.getSheetAt(i).getRow(j).getCell(1).getStringCellValue();
				 * System.out.println(data0+" "+data1); }
				 */
				//STEP 3 - Once column is identified then scan entire testcase coluumn to identify purchase testcase row
				//if first row present go next
				while(rows.hasNext()){
					Row r=rows.next();
					if(r.getCell(column).getStringCellValue().equalsIgnoreCase("Purchase")) {
						//after you grab purchase testcase row pull all the data of the row 
						Iterator<Cell> cv=r.cellIterator();
						while(cv.hasNext()) {
							//cv.next().getStringCellValue();
							System.out.println(cv.next().getStringCellValue());
						}
					}
					
				}

		  }
	  }
  }
  

}
