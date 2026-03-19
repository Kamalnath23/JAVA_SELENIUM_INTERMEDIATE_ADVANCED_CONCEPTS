package Kamal.JavaSelenium.Chapter11_CDP;

import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.devtools.DevTools;
import org.openqa.selenium.devtools.v139.emulation.Emulation;
import org.openqa.selenium.devtools.v145.network.Network;
import org.openqa.selenium.devtools.v145.network.model.Request;
import org.openqa.selenium.devtools.v145.network.model.Response;
import org.testng.annotations.BeforeTest;
//import org.seleniumhq.selenium:selenium-devtools-v145:4.35.0;

public class Lesson5_NetworkLogActivity_Test {
	ChromeDriver driver;
	DevTools devTools;

	@Test
	public void SeeGeoLocationTextTest() throws InterruptedException {
		driver.get("https://www.rahulshettyacademy.com/angularAppdemo/");
		Thread.sleep(4000);
		System.out.println(driver.getTitle());
		System.out.println("After web page load");
		WebElement lib_button = driver.findElement(By.xpath("//button[@class=\"btn btn-primary\"]"));
		System.out.println("Before button click");
		lib_button.click();
		Thread.sleep(4000);
		System.out.println("After button click");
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
		// options.addArguments("--incognito");
		// Setup the correct chromedriver binary using WebDriverManager
		//WebDriverManager.chromedriver().setup();
		try {
			driver = new ChromeDriver(options); // Launch Chrome browser with specified options
			devTools = driver.getDevTools();
			devTools.createSession();
			devTools.send(Network.enable(Optional.empty(), Optional.empty(), Optional.empty(),Optional.empty(), Optional.empty()));
			
			//second coded event
			devTools.addListener(Network.requestWillBeSent(), request ->{
				Request req= request.getRequest();
				String url= req.getUrl();
				System.out.println("REQUEST GET URL: "+url+ " and method is "+req.getMethod() );
				
			});
			
			//event will get fired when we get response back. (1st coded)
			devTools.addListener(Network.responseReceived(), response ->{
				//response.getResponse().getStatus();
				Response res= response.getResponse();
				System.out.println("RESPONSE GET URL "+res.getUrl() +" and method is "+res.getStatus());
				System.out.println("RESPONSE GET STATUS: "+res.getStatusText());
	});
		} finally {
			if (driver != null) {
				// driver.quit(); //Close the browser to avoid leftover processes
			}
		}

	}

}
