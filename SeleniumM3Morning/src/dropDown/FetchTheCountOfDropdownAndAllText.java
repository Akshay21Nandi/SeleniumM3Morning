package dropDown;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class FetchTheCountOfDropdownAndAllText {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("http://127.0.0.1:5502/dummySingleDropDown.html");
		WebElement dd= driver.findElement(By.id("Food Menu"));
		Select s= new Select(dd);
		List<WebElement>opts=s.getOptions();
		System.out.println(opts.size());
		for(WebElement opt:opts) {
			System.out.println(opt.getText());
		}
        driver.quit();
	}

}
