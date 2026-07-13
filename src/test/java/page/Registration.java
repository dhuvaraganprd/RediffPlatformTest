package page;

import java.io.FileInputStream;
import java.util.List;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

import data.ExcelUtils;

public class Registration {
	
	WebDriver driver;
	Properties props=new Properties();
	FileInputStream fis;
	ExcelUtils data=new ExcelUtils();
	
	public Registration(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver,this);
	}
	
	@FindBy(xpath="//input[@placeholder='Enter your full name']") WebElement name;
	@FindBy(xpath="//input[starts-with(@id,'login')]") WebElement mail;
	@FindBy(xpath="//input[starts-with(@name,'btnchkavail')]") WebElement checkAvailability;
	@FindBy(xpath="//tbody/tr[1]/td[1]/input[1]") WebElement optionId;
	@FindBy(xpath="//input[@id='newpasswd']") WebElement password;
	@FindBy(xpath="//input[@id='newpasswd1']") WebElement rePassword;

	@FindBy(xpath="//select[starts-with(@name,'DOB_Day')]") WebElement day;
	@FindBy(xpath="//select[starts-with(@name,'DOB_Month')]") WebElement month;
	@FindBy(xpath="//select[starts-with(@name,'DOB_Year')]") WebElement year;

	@FindBy(xpath="//input[@value='m']") WebElement male;
	@FindBy(xpath="//input[@value='f']") WebElement female;

	@FindBy(xpath="//select[@id='country']") WebElement country;
	@FindBy(xpath="//select[starts-with(@name,'city')]") WebElement city;

	@FindBy(xpath="//input[starts-with(@name,'chk_altemail')]") WebElement alternateIdCheck;
	@FindBy(xpath="//input[@id='mobno']") WebElement mobile;
	

	@FindBy(xpath="//select[contains(@name,'hintq')]") WebElement securityQ;
	@FindBy(xpath="//input[contains(@name,'hinta')]") WebElement securityA;
	@FindBy(xpath="//input[contains(@name,'mothername')]") WebElement motherName;
	
	
	public void fillRegistrationForm() throws Exception{
		
		fis=new FileInputStream(System.getProperty("user.dir")+"/src/test/resources/config.properties");
		props.load(fis);
		String filename=props.getProperty("dataFileName");
		
		String nameData=data.getCellData(filename,1,0);
		name.sendKeys(nameData);
		
		String idData=data.getCellData(filename,1,1);
		mail.sendKeys(idData);
		
		checkAvailability.click();
		optionId.click();
		
		String pwdData=data.getCellData(filename,1,2);
		password.sendKeys(pwdData);
		
		String repwdData=data.getCellData(filename,1,2);
		rePassword.sendKeys(repwdData);
		
		String dobData=data.getCellData(filename,1,3);
		String dobArray[]=dobData.split("-");
		
		Select s=new Select(day);
		s.selectByVisibleText(dobArray[0]);
		
		Select s1=new Select(month);
		s1.selectByVisibleText(dobArray[1].toUpperCase());
		
		Select s2=new Select(year);
		s2.selectByVisibleText(dobArray[2]);
		
		String genderData=data.getCellData(filename,1,4);
		if(genderData.equalsIgnoreCase("male")) {
			male.click();
		}else {
			female.click();
		}
		
		String countryData=data.getCellData(filename,1,5);
		Select s3=new Select(country);
		s3.selectByVisibleText(countryData);
		
		String cityData=data.getCellData(filename,1,6);
		Select s4=new Select(city);
		s4.selectByVisibleText(cityData);
		
		alternateIdCheck.click();
		
		String securityQData=data.getCellData(filename,1,7);
		Select s5=new Select(securityQ);
		s5.selectByVisibleText(securityQData);
		
		String securityAData=data.getCellData(filename,1,8);
		securityA.sendKeys(securityAData);
		
		String motherNameData=data.getCellData(filename,1,9);
		motherName.sendKeys(motherNameData);
		
		String mobileData=data.getCellData(filename,1,10);
		mobile.sendKeys(mobileData);
		
	}
	
	public void getCountryNames() {
		
		Select s3=new Select(country);
		List<WebElement> countryOptions=s3.getOptions();
		
		System.out.println("Total count of countries : "+countryOptions.size());
		System.out.println("All the available country names :");
		for(WebElement i:countryOptions) {
			System.out.println(i.getAttribute("label")+" ");
		}
	}
	
	public String selectedCountry() {
		Select s3=new Select(country);
		return s3.getFirstSelectedOption().getAttribute("label");
	}
	
}
