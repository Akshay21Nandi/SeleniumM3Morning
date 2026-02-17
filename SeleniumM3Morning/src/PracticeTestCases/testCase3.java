package PracticeTestCases;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class testCase3 {

	public static void main(String[] args) throws AWTException {
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.selenium.dev/");
        driver.manage().window().maximize();
        WebElement ele = driver.findElement(By.xpath("//span[text()='Downloads']"));
        ele.click();
        List<WebElement> ele1= driver.findElements(By.xpath("//a[text()='4.39.0 (December 06, 2025)']"));
        Actions act = new Actions(driver);
        Robot r =new Robot();
        for(WebElement el : ele1) {
        	String link = el.getAttribute("href");
        	if(link.contains("selenium-java")) { 
        		continue;
        		}
        	act.contextClick(el).perform();
        	r.keyPress(KeyEvent.VK_DOWN);
        	r.keyRelease(KeyEvent.VK_DOWN);
        	r.keyPress(KeyEvent.VK_ENTER);
        	r.keyRelease(KeyEvent.VK_ENTER);
       	
        }
        String Parent = driver.getWindowHandle();
        Set<String> wins = driver.getWindowHandles();
        for(String win: wins) {
        	driver.switchTo().window(win);
        	System.out.println(driver.getTitle());
        }
        driver.switchTo().window(Parent);
        driver.close();
       
	}

}
