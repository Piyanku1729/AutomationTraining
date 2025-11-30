package pck;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class TradeDepoLogin {
	
	WebDriver driver;
	
	@BeforeTest
	
	public void setup() {
		System.setProperty("webdriver.chrome.driver", "Drivers//chromedriver.exe");
		driver = new ChromeDriver();
		
		
	}

	
	@Test
	public void OpenUrl() {
		driver.get("https://tradedepot.co.nz/");
	}
	
	

	@AfterTest
	public void teardown() {
		//driver.close();
	}
	
	
	

}
