package pageObjectModel;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPOM {
     //declaration
	@FindBy(id="email")
	private WebElement emailTF;
	@FindBy(id="pass")
	private WebElement passTF;
	@FindBy(name="login")
	private WebElement loginbtn;
	
	//initialization
	public LoginPOM(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	
	//utilization
	public void getEmailTF() {
		emailTF.sendKeys("admin");
	}
	public void getPassTF() {
		passTF.sendKeys("admin@123");
	}
	public void getLoginbtn() {
		loginbtn.click();
	}
	
}
