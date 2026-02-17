package Iframe;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class FrameProgram1 {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.get("http://127.0.0.1:5502/iframe/mainpage.html");
		//usn
		WebElement usn = driver.findElement(By.tagName("input"));
		usn.sendKeys("Admin");
		driver.switchTo().frame(0);
		//psw
		WebElement psw=driver.findElement(By.id("i2"));
		psw.sendKeys("Admin@123");
		driver.switchTo().frame(0);
		//cnfpsw
		WebElement CnfPws=driver.findElement(By.id("i3"));
		CnfPws
		.sendKeys("Admin@123");
		driver.switchTo().parentFrame();
		driver.switchTo().defaultContent();
		usn.clear();
		
	}

}
