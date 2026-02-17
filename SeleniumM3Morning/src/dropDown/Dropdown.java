package dropDown;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Dropdown {

	public static void main(String[] args) {
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.facebook.com/r.php?entry_point=login");
		WebElement day= driver.findElement(By.id("day"));
		Select s = new Select(day);
		//s.selectByIndex(0);
		s.selectByVisibleText("1");
		//s.selectByValue("1");
		
		//month dropdown
		WebElement mon= driver.findElement(By.id("month"));
		Select s1 = new Select(mon);
//		s1.selectByIndex(3);
		s1.selectByVisibleText("Feb");
//		s1.selectByValue("3");
		
		//year dropdown
		WebElement yr= driver.findElement(By.id("year"));
		Select s2 = new Select(yr);
//		s2.selectByIndex(3);
//		s2.selectByVisibleText("2022");
		s2.selectByValue("2024");
		
		
		List<WebElement> months = s1.getOptions();
		for(WebElement e : months) {
			System.out.println(e.getText());
		}
		driver.quit();
	}
	

}
