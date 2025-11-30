package pck;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Iterator;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class dataProviderPractice {

	WebDriver driver;

	@BeforeTest
	public void setup() {
		System.setProperty("webdriver.chrome.driver", "Drivers//chromedriver.exe");
		driver = new ChromeDriver();
	}

	@Test(dataProvider = "keywordData")
	public void testLogin(String keyword) {
		driver.get("https://tradedepot.co.nz/login.php");
		driver.manage().window().maximize();
		WebElement emailField = driver.findElement(By.id("login_email"));
		emailField.sendKeys(keyword);
		WebElement passwordField = driver.findElement(By.id("login_pass"));
		passwordField.sendKeys(keyword);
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
				"C:\\Selenium\\AutomationTrainingQCGlobal\\AutomationTraining\\src\\test\\resources\\TradeDepotLoginKeywords.xlsx"));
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
