package basicScript;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class DemoWebShop {

	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		WebElement email= driver.findElement(By.className("ico-login"));
		email.click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//input[@value='Log in']")).submit();
		Thread.sleep(2000);
		WebElement error = driver.findElement(By.xpath("//span[contains(text(),'Login was unsuccessful.')]"));
		System.out.println(error.getText());
		driver.quit();
	}

}
