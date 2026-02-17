package group;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class TestCase4 {
   @Test(groups = { "Regression","master"})
   public void get()
   {
	   WebDriver driver = new ChromeDriver();
	   driver.get("https://www.fb.com");
	   driver.getCurrentUrl();
	   
   }
}
