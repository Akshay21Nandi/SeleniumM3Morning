package group;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class TestCase2 {
	@Test(groups ={"System","master"})
	public void getattribute() {
	ChromeDriver driver = new ChromeDriver();
	driver.get("http://127.0.0.1:5502/dummy.html");
	
	WebElement usn = driver.findElement(By.id("i1"));
	usn.clear();
	
	usn.sendKeys("Akshay@123");
	
	}
}
