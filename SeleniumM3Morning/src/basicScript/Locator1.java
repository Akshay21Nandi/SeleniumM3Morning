package basicScript;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class Locator1 {
	  public static void main(String[] args) {
			ChromeDriver driver=new ChromeDriver();
			driver.get("https://www.facebook.com/");
			driver.findElement(By.name("email")).sendKeys("Akshay@gmail.com");
			driver.findElement(By.id("pass")).sendKeys("Akshay@123");
			driver.findElement(By.name("login")).click();
			driver.close();
}
}
