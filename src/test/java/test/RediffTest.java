package test;

import java.io.FileInputStream;
import java.net.URL;
import java.time.Duration;
import java.util.Properties;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.Platform;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import data.ExcelUtils;
import page.Registration;
import page.VisitorPage;


public class RediffTest {
	WebDriver driver;
	Properties props=new Properties();
	FileInputStream fis;
	ExcelUtils data=new ExcelUtils();
	Registration register;
	Logger log;
	
  @BeforeClass
  public void setUp() throws Exception {
	 
	  fis=new FileInputStream(System.getProperty("user.dir")+"/src/test/resources/config.properties");
	  props.load(fis);
	  String browser=props.getProperty("browser");
	  
	  log=LogManager.getLogger(this.getClass());
	  log.info("test started");
	  
	  
	  
//	  	URL huburl = new URL("http://localhost:4444/wd/hub");
//		DesiredCapabilities cap = new DesiredCapabilities();
//		//cap.setPlatform(Platform.WIN11); //cap.setPlatform(Platform.MAC);
//		cap.setBrowserName("chrome");
//		//cap.setBrowserName("MicrosoftEdge");
//
//		driver = new RemoteWebDriver(huburl, cap);

		
		
		

	  
	  
	  
	  
	  
	  
	  
	  
	  
	  
	  if(browser.equalsIgnoreCase("chrome")) {
		  driver=new ChromeDriver();
	  }else if(browser.equalsIgnoreCase("edge")) {
		  driver=new EdgeDriver();
	  }
	  else {
		  System.out.println("Invalid Browser try with chrome and edge");
		  Assert.fail();
		  return;
	  }
		
	  driver.get(props.getProperty("weblink"));
	  driver.manage().window().maximize();
	  driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	  Assert.assertTrue(true);
	}
  
  @Test(priority=1)
  public void newRediffIdTest() {
	  VisitorPage visitor=new VisitorPage(driver);
	  driver=visitor.clickNewUser();
  }
  
  @Test(priority=2,dependsOnMethods= {"newRediffIdTest"})
  public void fillRegistrationForm() throws Exception {
	  register=new Registration(driver);
	  register.fillRegistrationForm();
  }
  
  @Test(priority=3,dependsOnMethods= {"fillRegistrationForm"})
  public void getCountryName() throws Exception {
	  register=new Registration(driver);
	  register.getCountryNames();	  
  }
  
  @Test(priority=4,dependsOnMethods= {"fillRegistrationForm"})
  public void validateCountrySelected() throws Exception {
	  
	  register=new Registration(driver);
	  fis=new FileInputStream(System.getProperty("user.dir")+"/src/test/resources/config.properties");
	  props.load(fis);
	  String filename=props.getProperty("dataFileName");
	  
	  String countrySelectOptionData=data.getCellData(filename,1,11);
	  String selectedCountry=register.selectedCountry();
	  
	  System.out.println("Selected Country Name : "+selectedCountry);
	  Assert.assertEquals(countrySelectOptionData, selectedCountry);
	  System.out.println("Selected country is validated against expected country");
	  
  }
  
  @AfterClass
  public void driverClose() {
	  if(driver!=null) {
		 driver.quit();
	  }
  }
}
