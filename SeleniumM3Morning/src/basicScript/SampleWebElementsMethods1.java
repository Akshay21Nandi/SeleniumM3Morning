package basicScript;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class SampleWebElementsMethods1{

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.get("http://127.0.0.1:5502/dummy.html");
		driver.manage().window().maximize();
		Thread.sleep(2000);
		WebElement ele = driver.findElement(By.cssSelector("input[name='n1']"));
		if(ele.isDisplayed())
		{
			if(ele.isEnabled())
				ele.sendKeys("Admin");
			else
				System.out.println("ele in disabled");
		}else
			System.out.println("Ele not displayed");
		
	}
}