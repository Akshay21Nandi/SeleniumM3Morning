package testNg;

import org.openqa.selenium.By;
import org.testng.annotations.Test;

public class ParallelTest extends CrossBrowserSetUp {
   @Test
   public void tc()
   {
	   driver.findElement(By.id("email")).sendKeys("akshay@gmail.com");
	   driver.findElement(By.id("pass")).sendKeys("admin@2003");
	   driver.findElement(By.name("login")).click();
   }
}
