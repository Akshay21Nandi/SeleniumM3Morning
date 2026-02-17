package testNg;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

//1. navigate facebook
//2.inspect the email TF, store it into a ref var
//3. pass the value inside the text
//4.refesh the page
//5.ref --> pass
public class testcase_3 {
     public static void main(String agrs[]) {
    	 WebDriver driver = new ChromeDriver();
    	 driver.get("https://www.facebook.com/");
    	 driver.manage().window().maximize();
    	 driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    	 WebElement ele1=driver.findElement(By.id("email"));
    	 ele1.sendKeys("Admin@gmail.com");
    	 WebElement ele2=driver.findElement(By.id("pass"));
    	 ele2.sendKeys("Admin@123");
    	 driver.navigate().refresh();
    	 ele1.sendKeys("Admin@gmail.com");
    	 
    		
    	 
     }
}
