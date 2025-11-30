package pck;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Iterator;
import java.io.File;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class Cls {

	WebDriver driver;

	@BeforeTest

	public void setup() {
		System.setProperty("webdriver.chrome.driver", "Drivers//chromedriver.exe");
		driver = new ChromeDriver();

	}

	@Test(dataProvider = "InputData")
	public void GoogleSearch(String keyword) {
		driver.get("https://www.google.com");
		

	}

	@AfterTest
	public void teardown() {
		// driver.close();

	}

	@DataProvider(name = "InputData")
	public Object[][] getData() throws IOException {

		FileInputStream fis = new FileInputStream(new File("C:\\Users\\priyanka sharma\\Downloads\\TestData.xlsx"));

		Workbook workbook = new XSSFWorkbook(fis);

		Sheet sheet = workbook.getSheetAt(0);

		int rowCount = sheet.getPhysicalNumberOfRows();
		Object[][] data = new Object[rowCount - 1][1]; // exclude header
		Iterator<Row> rows = sheet.iterator();
		rows.next(); // skip header
		int i = 0;
		while (rows.hasNext()) {
			Row row = rows.next();
			data[i][0] = row.getCell(0).getStringCellValue();
			i++;

		}

		workbook.close();
		fis.close();
		return data;

	}
}
