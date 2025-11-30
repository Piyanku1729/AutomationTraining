package pck;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Iterator;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class MultipleFieldsDataProvider {

	WebDriver driver;
	//String excelPath = "C:\\Users\\priyanka sharma\\Documents\\TestDataExcel.xlsx";
	String excelPath = "src/test/resources/ContactUsTestData.xlsx";

	@BeforeMethod
	public void setup() {
		System.setProperty("webdriver.chrome.driver", "Drivers//chromedriver.exe");
		driver = new ChromeDriver();

	}

	@Test(dataProvider = "testdata")
	public void FirearmContactPage(String Name, String Email, String Subject, String Message, String expectedResult,
			int rowIndex) throws IOException {

		String actualText = "";
		String status = "";

		try {
		driver.get("https://automationexercise.com/contact_us");
		driver.manage().window().maximize();

		WebElement name = driver.findElement(By.name("name"));
		WebElement email = driver.findElement(By.name("email"));
		WebElement subject = driver.findElement(By.name("subject"));
		WebElement message = driver.findElement(By.id("message"));

		WebElement submitbutton = driver.findElement(By.name("submit"));
		

		name.sendKeys(Name);
		email.sendKeys(Email);
		subject.sendKeys(Subject);
		message.sendKeys(Message);
		submitbutton.click();
		Alert alert = driver.switchTo().alert();
		alert.accept();

		actualText = driver.findElement(By.cssSelector("div.status.alert.alert-success")).getText();

		if (actualText.equalsIgnoreCase(expectedResult.trim())) {
			status = "Pass";
		} else {
			status = "Fail";

		}
	} catch(Exception e) {
		actualText = e.getMessage();
		status = "Fail - Exception";
	} finally {
		writeResultToExcel(rowIndex, actualText, status);
	}}

	@AfterMethod
	public void teardown() {
		if (driver != null) {
			driver.close();

		}
	}

	@DataProvider(name = "testdata")
	public Object[][] getData() throws IOException {
		FileInputStream fis = new FileInputStream(new File(excelPath));
		Workbook wb = new XSSFWorkbook(fis);
		Sheet sh = wb.getSheetAt(0);
		int rowCount = sh.getPhysicalNumberOfRows();
		Object[][] data = new Object[rowCount - 1][6];
		DataFormatter fm = new DataFormatter();
		Iterator<Row> rows = sh.iterator();
		rows.next();
		int i = 0;
		while (rows.hasNext()) {
		Row row = rows.next();

		Cell Name = row.getCell(2);
		Cell Email = row.getCell(3);
		Cell Subject = row.getCell(4);
		Cell Message = row.getCell(5);
		Cell ExpectedResult = row.getCell(6);
		data[i][0] = Name != null ? fm.formatCellValue(Name).trim() : "";

		data[i][1] = Email != null ? fm.formatCellValue(Email).trim() : "";

		data[i][2] = Subject != null ? fm.formatCellValue(Subject).trim() : "";

		data[i][3] = Message != null ? fm.formatCellValue(Message).trim() : "";

		data[i][4] = ExpectedResult != null ? fm.formatCellValue(ExpectedResult).trim() : ""; // Expected result

		data[i][5] = i + 1; // Keep row index

		i++;

	}

	wb.close();
	fis.close();
	return data;
	}

	
	public void writeResultToExcel(int rowIndex, String actualResult, String status) throws IOException {

		FileInputStream fis = new FileInputStream(excelPath);

		Workbook workbook = new XSSFWorkbook(fis);

		Sheet sheet = workbook.getSheetAt(0);

		Row row = sheet.getRow(rowIndex + 0); // +1 because 1st row is header

		if (row == null)

			row = sheet.createRow(rowIndex + 0);

		Cell actualCell = row.createCell(7); // Column H → Actual Result

		actualCell.setCellValue(actualResult);

		Cell resultCell = row.createCell(8); // Column I → Pass/Fail

		resultCell.setCellValue(status);

		fis.close();

		FileOutputStream fos = new FileOutputStream(excelPath);

		workbook.write(fos);

		fos.close();

		workbook.close();

		System.out.println("Result written to Excel for Row: " + (rowIndex + 1));

	}

}
