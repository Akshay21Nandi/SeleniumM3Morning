package basicScript;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class CssSelector {

	public static void main(String[] args) {
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://www.facebook.com/");
		driver.findElement(By.cssSelector("input[id='email']")).sendKeys("Akshay");
		driver.findElement(By.cssSelector("input[id='pass']")).sendKeys("Akshay@123");
		driver.findElement(By.cssSelector("button[type='submit']")).click();
	}

}
