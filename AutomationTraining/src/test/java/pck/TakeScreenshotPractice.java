package pck;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.io.FileHandler;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class TakeScreenshotPractice {
	WebDriver driver;

	@BeforeTest
	public void setup() {
		System.setProperty("webdriver.chrome.driver", "Drivers//chromedriver.exe");
		driver = new ChromeDriver();
	}

	@Test
	public void capturePassed() throws InterruptedException, IOException {
		driver.get("https://firearmportal.pms.mishainfotech.com/login");
		driver.manage().window().maximize();
		driver.findElement(By.id("email")).sendKeys("priyankasharma.mishainfotech@gmail.com");
		driver.findElement(By.id("password")).sendKeys("Admin@123");
		 WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		    WebElement recaptchaIframe = wait.until(
		        ExpectedConditions.presenceOfElementLocated(By.xpath("//iframe[@title='reCAPTCHA']"))
		    );
		    driver.switchTo().frame(recaptchaIframe);

		    WebElement checkbox = wait.until(
		        ExpectedConditions.elementToBeClickable(By.cssSelector("div.recaptcha-checkbox-border"))
		    );
		    checkbox.click();

		    driver.switchTo().defaultContent();
		    Thread.sleep(3000);

		    driver.findElement(By.xpath("//*[@id='root']/div[2]/div/div[2]/form/button")).click();
		    File screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
		    File destination = new File("C:\\Selenium\\AutomationTrainingQCGlobal\\AutomationTraining\\Screenshots\\Passed\\pass.png");
		    FileHandler.copy(screenshot, destination);
		}

	@AfterTest
	public void teardown() {
		driver.close();

	}
}
