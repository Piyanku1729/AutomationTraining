package pck;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Iterator;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class dataProviderSignUp {
	WebDriver driver;

	@BeforeTest
	public void setup() {
		System.setProperty("webdriver.chrome.driver", "Drivers//chromedriver.exe");
		driver = new ChromeDriver();
	}

	@Test(dataProvider = "keywordData")
	public void signUp(String keyword) throws InterruptedException {
		driver.get("https://tradedepot.co.nz/login.php?action=create_account");
		driver.manage().window().maximize();
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

		WebElement emailField = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@id='FormField_1_input']")));

		//WebElement emailField = driver.findElement(By.xpath("//input[@id='FormField_1_input']"));
		emailField.sendKeys(keyword);
		Thread.sleep(5000);
		WebElement passwordField = driver.findElement(By.id("FormField_2_input"));
		passwordField.sendKeys(keyword);
		WebElement confirmPassword = driver.findElement(By.id("FormField_3_input"));
		confirmPassword.sendKeys(keyword);

		WebElement firstName = driver.findElement(By.id("FormField_4_input"));
		firstName.sendKeys(keyword);

		WebElement lasttName = driver.findElement(By.id("FormField_5_input"));
		lasttName.sendKeys(keyword);

		WebElement compName = driver.findElement(By.id("FormField_6_input"));
		compName.sendKeys(keyword);

		WebElement address = driver.findElement(By.id("FormField_8_input"));
		address.sendKeys(keyword);

		WebElement suburb = driver.findElement(By.id("FormField_9_input"));
		suburb.sendKeys(keyword);

		WebElement city = driver.findElement(By.id("FormField_10_input"));
		city.sendKeys(keyword);

		WebElement zip = driver.findElement(By.id("FormField_13_input"));
		zip.sendKeys(keyword);

		WebElement country = driver.findElement(By.id("FormField_11_input"));
		country.sendKeys(keyword);
		WebElement mobile = driver.findElement(By.id("FormField_7_input"));
		mobile.sendKeys(keyword);
		WebElement iframe = driver.findElement(By.xpath("(//iframe[contains(@src, 'google.com/recaptcha')])[1]"));
		driver.switchTo().frame(iframe);
		WebElement checkbox = driver.findElement(By.cssSelector("div.recaptcha-checkbox-border"));
		checkbox.click();
		driver.switchTo().defaultContent();
		WebElement signInButton = driver.findElement(By.xpath("//input[@class='button button--primary']"));
		signInButton.click();

	}

	@AfterTest
	public void tearDown() {
		if (driver != null) {
			driver.close();
		}
		
	}

	@DataProvider(name = "keywordData")
	public Object[][] getData() throws IOException {
		FileInputStream fis = new FileInputStream(new File(
				"C:\\Selenium\\AutomationTrainingQCGlobal\\AutomationTraining\\src\\test\\resources\\TradeDepotSignUpKeywords.xlsx"));
		Workbook wb = new XSSFWorkbook(fis);
		Sheet sh = wb.getSheetAt(0);

		int rowCount = sh.getPhysicalNumberOfRows();
		Object[][] data = new Object[rowCount - 1][1];
		Iterator<Row> rows = sh.iterator();
		rows.next();
		int i = 0;
		while (rows.hasNext()) {
			Row row = rows.next();
			data[i][0] = row.getCell(0).getStringCellValue();
			i++;
		}
		wb.close();
		fis.close();
		return data;

	}

}
