package MouseActions;

import org.openqa.selenium.By;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Scroll {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demoapps.Qspiders.com/ui/scroll/newTabVertical");
		Thread.sleep(2000);
		WebElement ele = driver.findElement(By.xpath("//h1[text()='4. Intellectual property rights']"));
		Actions act = new Actions(driver);
		Point loc = ele.getLocation();
		act.scrollByAmount(loc.getX(),loc.getY()).perform();
		
       //act.scrollToElement(ele).perform();	
       }

}
