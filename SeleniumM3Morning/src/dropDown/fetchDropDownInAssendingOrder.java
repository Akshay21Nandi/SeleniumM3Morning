package dropDown;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class fetchDropDownInAssendingOrder {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.facebook.com/r.php?entry_point=login");
		WebElement dd= driver.findElement(By.id("month"));
		Select s= new Select(dd);
		List<WebElement>opts=s.getOptions();
		ArrayList<String> l=new ArrayList<String>();
		for(WebElement opt:opts) {
			l.add(opt.getText());
		}
		Collections.sort(l);
		for(String l1:l){
			System.out.println(l1);
		}
		
	}

}
