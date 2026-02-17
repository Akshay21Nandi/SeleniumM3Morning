package basicScript;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ActionMethods {

	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.facebook.com/");
		WebElement email= driver.findElement(By.id("email"));
		email.sendKeys("Akshay");
		Thread.sleep(2000);
		email.clear();
		Thread.sleep(2000);
		driver.findElement(By.name("login")).submit();
		
		
	}

}
