package Iframe;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FrameProgram2 {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.get("http://127.0.0.1:5502/iframe2/mainpage.html");
		//usn
		WebElement usn = driver.findElement(By.id("i3"));
		usn.sendKeys("Admin");
		Thread.sleep(1000);
		usn.clear();
		//move to frame1 and enter password
		driver.switchTo().frame(0);
		//psw
		WebElement psw=driver.findElement(By.id("i1"));
		psw.sendKeys("Admin@123");
		//back to mainpage
		driver.switchTo().defaultContent();
		//move to frame2 and enter the password again
		driver.switchTo().frame(1);
		//cnfpsw
		Thread.sleep(1000);
		WebElement CnfPws=driver.findElement(By.id("i2"));
		CnfPws.sendKeys("Admin@123");
		//select the password
		CnfPws.sendKeys(Keys.CONTROL+"a");
		//copy the password
		CnfPws.sendKeys(Keys.CONTROL+"c");
		//back to main page
		driver.switchTo().defaultContent();
		Thread.sleep(1000);
		//paste the password into username
		usn.sendKeys(Keys.CONTROL+"V");
		
		
		
//		driver.switchTo().parentFrame(); -->back to immidate parent frame
//		driver.switchTo().defaultContent(); -->back to main page
//		usn.clear();
}
}
