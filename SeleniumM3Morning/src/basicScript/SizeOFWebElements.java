package basicScript;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class SizeOFWebElements {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver. manage().window().maximize();
		driver.get("https://demoapps.qspiders.com/ui/scroll/newTabVertical");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		WebElement ele = driver.findElement(By.xpath("//h1[text()='4. Intellectual property rights']"));
		Dimension size =ele.getSize();
		System.out.println("Height :" +size.getHeight());
		System.out.println("width :"+size.getWidth());
	}

}
