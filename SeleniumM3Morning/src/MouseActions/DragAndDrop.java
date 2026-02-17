package MouseActions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class DragAndDrop {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.get("https://demoapps.qspiders.com/ui/drugDrop/dragToCorrect?sublist=2");
		driver.manage().window().maximize();
		WebElement src =driver.findElement(By.xpath("//div[text()='Mobile Charger']"));
		WebElement dst =driver.findElement(By.xpath("//div[@class='container-drag']//section[2]/div[2]"));
	    Actions act = new Actions(driver);
		act.dragAndDrop(src, dst).perform();
	}

}
