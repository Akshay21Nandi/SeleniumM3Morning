package basicScript;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class CheckUncheck {
	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("http://127.0.0.1:5502/demoCheckbox.html");
		List<WebElement> links= driver.findElements(By.xpath("//input"));
		for(int i=0; i<links.size();i++) {
			WebElement link = links.get(i);
			link.click();
			
		}
		for(int i= links.size()-1; i>=0; i--) {
			WebElement link = links.get(i);
			link.click();
		}
		
}
}