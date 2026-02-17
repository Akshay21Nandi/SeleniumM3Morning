package basicScript;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class CountAllLinks2 {
	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.flipkart.com/");
		List<WebElement> links= driver.findElements(By.xpath("//a"));
		for(int i= links.size()-1; i>=0; i--) {
			WebElement link = links.get(i);
			String ele = link.getAttribute("href");
			System.out.println(i+1 +"   "+ele);
		}
		driver.quit();
	}

}
