package pck;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class FileUpload {

	WebDriver driver;

	@BeforeTest
	public void setup() {
		System.setProperty("webdriver.chrome.driver", "Drivers//chromedriver.exe");
		driver = new ChromeDriver();

	}

	@Test
	public void file() {
		driver.get("https://demoqa.com/upload-download");
		WebElement uploadButton = driver.findElement(By.id("uploadFile"));
		uploadButton.sendKeys("Utils/sampleimage.png");

	}

	@AfterTest
	public void teardown() {
		driver.close();

	}

}
