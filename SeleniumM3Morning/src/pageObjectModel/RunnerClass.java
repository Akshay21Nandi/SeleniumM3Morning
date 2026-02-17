package pageObjectModel;

import org.testng.annotations.Test;

public class RunnerClass extends BaseClass {

	@Test
	public void login() {
		LoginPOM lp = new LoginPOM(driver);
		driver.get("https://www.facebook.com");
		lp.getEmailTF();
		lp.getPassTF();
		lp.getLoginbtn();
	}
}
