package ScrollActions;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ScrollRandomPage {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.get("http://demoapps.qspiders.com/ui/scroll/newTabVertical");
		driver.manage().window().maximize();
		JavascriptExecutor jse = (JavascriptExecutor)driver;
		Thread.sleep(2000);
		jse.executeScript("scrollBy(0,500);");
		Thread.sleep(2000);
		jse.executeScript("scrollBy(0,-500);");
	}

}
