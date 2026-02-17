package pageObjectModel;

import org.testng.annotations.Test;

public class HRm_Runner extends HRM_BaseClass {
	@Test
	public void login() {
		Login_OHRM_Pom lp = new Login_OHRM_Pom(driver);
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		lp.getEmailTF();
		lp.getPassTF();
		lp.getLoginbtn();
		
		
	}
}
