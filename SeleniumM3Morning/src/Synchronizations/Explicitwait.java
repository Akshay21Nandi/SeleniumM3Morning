package Synchronizations;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Explicitwait {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.facebook.com");
		driver.manage().window().maximize();
		WebDriverWait ew = new WebDriverWait(driver,Duration.ofSeconds(10));
		Boolean value = ew.until(ExpectedConditions.titleContains("Facebook"));
		if(value) {
			WebElement ele = driver.findElement(By.id("email"));
			ele.sendKeys("Admin");
		}else
			System.out.println("Title is not matching");

	}

}
