package testNg;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

public class TestCase2 extends TestBase{
    @Test
    public void linksfetch() {
    	List<WebElement> links= driver.findElements(By.xpath("//a"));
		for(WebElement link : links) {
			String ele = link.getAttribute("href");
			System.out.println(ele);
    }
}}
