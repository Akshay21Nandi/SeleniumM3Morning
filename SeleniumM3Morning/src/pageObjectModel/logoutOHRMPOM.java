package pageObjectModel;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class logoutOHRMPOM extends HRM_BaseClass{
   //declareation
	    @FindBy(xpath="//span[text()='Dashboard']")
	    private WebElement dash;
	    
	    @FindBy(xpath="//span[@class='oxd-userdropdown-tab']")
	    private WebElement dropdown;
	    
	    @FindBy(xpath="//a[text()='Logout']")
	    private WebElement logout;
	    
	  //initialization
	  		public logoutOHRMPOM(WebDriver driver) {
	  			PageFactory.initElements(driver, this);
	  		}
	  		
	  		//utilization
	  		public WebElement getDash() {
	  			return dash;
	  		}
	  		public void getDropdown() {
	  			dropdown.click();
	  		}
	  		public void getLogout() {
	  			logout.click();
	  		}
}
