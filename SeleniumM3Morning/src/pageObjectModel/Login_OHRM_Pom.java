package pageObjectModel;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Login_OHRM_Pom {
	   //declaration
		@FindBy(name="username")
		private WebElement emailTF;
		@FindBy(name="password")
		private WebElement passTF;
		@FindBy(xpath="/button[@type='submit']")
		private WebElement loginbtn;
		
		//initialization
		public Login_OHRM_Pom(WebDriver driver) {
			PageFactory.initElements(driver, this);
		}
		
		//utilization
		public void getEmailTF() {
			emailTF.sendKeys("Admin");
		}
		public void getPassTF() {
			passTF.sendKeys("admin123");
		}
		public void getLoginbtn() {
			loginbtn.click();
		}
}
