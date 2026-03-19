package Kamal.JavaSelenium.Chapter9_ExcelDataDrivenTest;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class Lesson4_DataProvider {
 
	// multiple set of data to our tests
	//array
	//5 sets of data as 5 arrays from data provider to your tests
	//then your test will run 5 times with 5 separates sets of data(array)
	
	@Test(dataProvider = "driveTest")
	public void testCaseData(String greeting, String communication, int id) {
		System.out.println("ID NO:"+id+" saying "+greeting+" and i like to "+communication+".");
	}
	@DataProvider(name="driveTest")
	public Object[][] getData() {
		Object [][] dp= {{"hello","text",1},{"bye","message",143},{"solo","call",456}};
		return dp;
		}

}
