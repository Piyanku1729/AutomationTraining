package pck;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Test;

//public class GroupsTest {

//WebDriver driver;
//	
//	@BeforeSuite	
//	
//	   public void setup() 
//	      {		
// 	System.setProperty("webdriver.chrome.driver", "Drivers//chromedriver.exe");
// 	driver = new ChromeDriver();
// 	driver.manage().window().maximize();
// 	    }
//	
	
//	@Test(groups= {"smoke"})
//	
//	public void openGoogle() {
//		 driver.get("https://www.google.com/");
//	}
//	
//	@Test(groups= {"regression"})
//	 
//	public void openYoutube() {
//		 driver.get("https://www.youtube.com/");
//	}
//	
//	@Test(groups= {"sanity"})
//	public void openTradeDepot() {
//		 driver.get("https://tradedepot.co.nz/");
//	}
//	
//	@Test(groups= {"EndToEnd"})
//	public void openSmileMakerCA() {
//		 driver.get("https://www.smilemakerscanada.com/");
//	}
	 
		@Test(groups = {"smoke", "regression", "sanity", "EndToEnd"})
		public class GroupsTest {

		    WebDriver driver;

		    @BeforeClass
		    public void setup() {
		        System.setProperty("webdriver.chrome.driver", "drivers/chromedriver.exe");
		        driver = new ChromeDriver();
		        driver.manage().window().maximize();
		    }

		    @Test(groups = {"smoke"})
		    public void openGoogle() {
		        driver.get("https://www.google.com/");
		    }

		    @Test(groups = {"regression"})
		    public void openYoutube() {
		        driver.get("https://www.youtube.com/");
		    }
		    @Test(groups= {"sanity"})
			public void openTradeDepot() {
				 driver.get("https://tradedepot.co.nz/");
			}
			
			@Test(groups= {"EndToEnd"})
			public void openSmileMakerCA() {
				 driver.get("https://www.smilemakerscanada.com/");
		
			}
	@AfterSuite
	 public void tearDown()
	   
    {
	   driver.close();
	   
             }
}

