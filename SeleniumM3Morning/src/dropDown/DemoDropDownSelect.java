package dropDown;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class DemoDropDownSelect {

	public static void main(String[] args) {
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("http://127.0.0.1:5502/MultiSelectDropDown.html");
		WebElement menu= driver.findElement(By.id("Food Menu"));
		Select Menu = new Select(menu);
//		Menu.selectByIndex(0);
		
		//s.selectByValue("1");
		boolean value=Menu.isMultiple();
		if(!value) {
			System.out.println("Element is single select dropdown");
		}
		else {
			System.out.println();
		}
		
		
	
		
		
//		List<WebElement> months = s1.getOptions();
//		for(WebElement e : months) {
//			System.out.println(e.getText());
//		}
//		driver.quit();
	}
	

	}


