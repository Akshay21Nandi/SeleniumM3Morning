package testNg;

import org.openqa.selenium.By;
import org.testng.annotations.Test;

public class TestCase1 extends TestBase{
   @Test
   public void FacebookLogin() {
	   driver.findElement(By.id("email")).sendKeys("akshay@gmail.com");
	   driver.findElement(By.id("pass")).sendKeys("admin@2003");
	   driver.findElement(By.name("login")).click();
	   
   }
}
