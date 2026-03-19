package Kamal.JavaSelenium.Chapter9_ExcelDataDrivenTest;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;

import org.testng.annotations.Test;

public class Lesson2_TestDataDriven {
  @Test
  public void dataDrivenTest2() {
	  String projectPath = System.getProperty("user.dir");
	  String filePath1 = projectPath + File.separator + "TestData.xlsx";
	  System.out.println("Project path is: "+projectPath); // D:\IT Skill Up Zone - Practicals\SeleniumJavaIntermediateAdvanced\SeleniumIntermediateAdvancedCourse\JavaSeleniumMaven\TestData.xlsx
	  ExcelUtils excel = new ExcelUtils(filePath1);
	  String value = excel.getCellData("testData", "Login", "Data1");
	  System.out.println("Value from excel is: "+value);
	  String value2 = excel.getCellData("testData", "AddProfile", "Data1");
	  System.out.println("Value from excel is: "+value2);
	  
  }
}
