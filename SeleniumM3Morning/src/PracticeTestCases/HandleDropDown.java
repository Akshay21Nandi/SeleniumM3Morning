package PracticeTestCases;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class HandleDropDown {

	public static void main(String[] args) throws AWTException, InterruptedException {
		WebDriver driver = new ChromeDriver(); 
        driver.manage().window().maximize();
        driver.get("https://www.flipkart.com/");
        driver.findElement(By.className("lNPl8b")).sendKeys("shoes");
        List<WebElement> ele = driver.findElements(By.xpath("//div[@class='URRkKz RzamwD']"));
        Actions act = new Actions(driver);
        Robot r = new Robot();
        for(WebElement eles:ele) {
        	if(eles.getText().equals("shoes for men puma")) {
        
        	r.keyPress(KeyEvent.VK_DOWN);
        	r.keyRelease(KeyEvent.VK_DOWN);
        	Thread.sleep(2000);
        	r.keyPress(KeyEvent.VK_ENTER);
        	r.keyRelease(KeyEvent.VK_ENTER);
        	eles.click();
        }
        
        
	}

}}
