package group;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class TestCase3 {
	@Test(groups ={"Regression","master"})
	public void seldev1() {
	WebDriver driver = new ChromeDriver();
	driver.get("http://www.facebook.com/");
	WebElement ele = driver.findElement(By.id("email"));
	ele.sendKeys("Akshay");
	ele.clear();
	driver.findElement(By.name("login")).submit();
	
//	driver.manage().window().maximize();
//	driver.manage().window().fullscreen();
//	
//	System.out.println(driver.getTitle());
//	System.out.println(driver.getCurrentUrl());
//	System.out.println(driver.getPageSource());
	}
}
