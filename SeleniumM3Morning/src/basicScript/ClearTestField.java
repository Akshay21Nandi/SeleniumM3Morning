package basicScript;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ClearTestField {
	public static void main(String[] args) throws InterruptedException{
		ChromeDriver driver = new ChromeDriver();
		driver.get("http://127.0.0.1:5502/dummy.html");
		Thread.sleep(2000);
		WebElement usn = driver.findElement(By.id("i1"));
		usn.clear();
		Thread.sleep(2000);
		usn.sendKeys("Akshay@123");
		Thread.sleep(2000);
		driver.quit();
}
}