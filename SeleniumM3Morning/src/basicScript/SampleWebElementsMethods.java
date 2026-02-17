package basicScript;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class SampleWebElementsMethods {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.get("http://127.0.0.1:5502/dummy.html");
		driver.manage().window().maximize();
		WebElement use = driver.findElement(By.id("i1"));
		Thread.sleep(2000);
		use.sendKeys(Keys.CONTROL+"a");
		Thread.sleep(2000);
		use.sendKeys(Keys.DELETE);
		Thread.sleep(2000);
		use.sendKeys("admin");
	}
}

