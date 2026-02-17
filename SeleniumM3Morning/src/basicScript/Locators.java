package basicScript;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class Locators {
  public static void main(String[] args) {
	ChromeDriver driver=new ChromeDriver();
	driver.get("http://127.0.0.1:5502/dummy.html");
	driver.findElement(By.name("n1")).sendKeys("Akshay");
	driver.findElement(By.name("n2")).sendKeys("Akshay@123");
	driver.findElement(By.className("c3")).click();
	driver.findElement(By.className("c4")).click();
	driver.findElement(By.id("check")).click();
	driver.findElement(By.tagName("a")).click();
//	driver.findElement(By.name("login")).click();
	
}
}
