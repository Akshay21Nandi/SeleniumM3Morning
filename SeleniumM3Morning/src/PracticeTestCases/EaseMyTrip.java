package PracticeTestCases;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class EaseMyTrip {

	public static void main(String[] args) throws InterruptedException {
//		WebDriver driver = new ChromeDriver();
//		driver.manage().window().maximize();
//		driver.get("https://www.easemytrip.com");
//		driver.findElement(By.xpath("[@type='text']"));
		
		    

		       

//		        
//		        	WebDriver driver = new ChromeDriver();
//		            driver.manage().window().maximize();
//		            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
//		            driver.get("https://www.easemytrip.com/");
//		            driver.findElement(By.id("ddate")).click();
//		            Thread.sleep(1000);
//		            for(int i=0;i<6;i++) {
//		                WebElement ele=driver.findElement(By.id("img2Nex"));
//		                ele.click();
//		                
//		            }
//		            WebElement ele2=driver.findElement(By.id("snd_5_10/07/2026"));
//		            ele2.click();
//		
		
		WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://www.easemytrip.com/");
        driver.findElement(By.id("ddate")).click();
        while(true) {
        	try {
        		driver.findElement(By.id("snd_5_10/07/2026")).click();
        		break;
        	}catch(Exception e) {
        		driver.findElement(By.id("img2Nex")).click();
        	}
        }
		
	}
	

}
