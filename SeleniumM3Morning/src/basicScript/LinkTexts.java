package basicScript;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class LinkTexts {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.selenium.dev/");
//		WebElement link=driver.findElement(By.linkText("Downloads"));
//		link.click();
//		Thread.sleep(2000);
//		WebElement partialLink=driver.findElement(By.partialLinkText("About"));
//		partialLink.click();
		WebElement link=driver.findElement(By.linkText("Register now!"));
		link.click();
		Thread.sleep(2000);
		WebElement partialLink=driver.findElement(By.partialLinkText("Register"));
		partialLink.click();
	}

}
