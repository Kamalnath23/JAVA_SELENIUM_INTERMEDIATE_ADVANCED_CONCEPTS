package Kamal.JavaSelenium.Chapter12_DataBaseConnectionToSeleniumTestCases;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Optional;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.devtools.v139.emulation.Emulation;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Lesson1_Test_JDBC_Connection {
	WebDriver driver;
  @Test
  public void test_JdbcConnection () throws SQLException, InterruptedException {
		String host="localhost";
		String port="3306";
		String databasename="qadbt";
		
		//Below is the syntax to connect to the database using JDBC connection
		Connection con = DriverManager.getConnection( "jdbc:mysql://" + host + ":" + port + "/"+databasename, "root", "Kamal98*");
		//Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/?user=root");
		/* "jdbc:mysql://" + host + ":" + port + "/databasename";
		 * "jdbc:mysql://" + localhost + ":" + 3306 + "/qadbt";
		 */
		
		Statement s = con.createStatement();//statement is like a road
		ResultSet rs = s.executeQuery("select * from EmployeeInfo where name='sam';");
		while(rs.next()) {
			 String l1= rs.getString("location");
			 int a1= rs.getInt("age");
			 System.out.println(l1+"\n"+a1);
			 
//			 driver.get("https://locations.dennys.com/search.html/");
//			 Thread.sleep(3600);
//			 driver.findElement(By.cssSelector("input#q")).sendKeys(rs.getString("location"));

		}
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
		//WebDriverManager.chromedriver().setup();
		try {
			driver = new ChromeDriver(options); // Launch Chrome browser with specified options
			// Print the title of the page
			
		} finally {
			if (driver != null) {
				// driver.quit(); //Close the browser to avoid leftover processes
			}
		}

	}
}
