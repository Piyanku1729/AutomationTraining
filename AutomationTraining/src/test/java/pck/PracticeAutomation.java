package pck;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class PracticeAutomation {
	WebDriver driver;

	@BeforeTest
	public void setup() {
		System.setProperty("webdriver.chrome.driver", "Drivers//chromedriver.exe");
		driver = new ChromeDriver();

	}

	@Test
	public void file() {
		driver.get("https://www.saucedemo.com/");
		List <WebElement> ele = driver.findElements(By.id("user-name"));
		
		System.out.println("List size: "+  ele.size());
		if(!ele.isEmpty()) {
			System.out.println("element is present");
			System.out.println("Displayed: " + ele.get(1).isDisplayed());
		}
		else {
			System.out.println("Element not present");
					
		}
		
		

	}

	@AfterTest														
	public void teardown() {
		driver.close();

	}


}
