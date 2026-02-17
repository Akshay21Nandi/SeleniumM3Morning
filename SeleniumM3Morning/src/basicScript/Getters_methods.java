package basicScript;

import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Getters_methods {

	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://baskinrobbinsindia.com/");
		Thread.sleep(2000);
		WebElement button= driver.findElement(By.xpath("//a[@href='https://baskinrobbins.dotpe.in/' and @class='btn button button--bgpink shop-btn-mobile']"));
//        System.out.println(button.getAttribute("class"));
		System.out.println(button.getTagName());
		
		//getCssValue
		System.out.println(button.getCssValue("background-color"));
		Thread.sleep(2000);
		Dimension s= button.getSize();
		System.out.println(s.getHeight());
		System.out.println(s.getWidth());
		
		System.out.println();
        driver.quit();
	}

}
