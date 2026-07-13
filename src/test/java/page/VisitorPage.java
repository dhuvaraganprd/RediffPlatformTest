package page;


import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class VisitorPage {
	WebDriver driver;
	
	public VisitorPage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver,this);
	}
	
	
	@FindBy(xpath="//a[normalize-space()='Get a new Rediffmail ID']" ) WebElement createActLink;
	public WebDriver clickNewUser() {
		driver.navigate().to(createActLink.getAttribute("href"));
		return driver;
	}
}
