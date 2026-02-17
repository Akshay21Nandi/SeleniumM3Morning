package group;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class TestCase1 {
   @Test(groups = {"Smoke","master"})
   public void seldev() {
	   WebDriver driver = new ChromeDriver();
	   driver.get("https://www.selenium.dev/downloads/");
	   driver.manage().window().maximize();
	   driver.findElement(By.partialLinkText("Register now!")).click();
	   }
}
