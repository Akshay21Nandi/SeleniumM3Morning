package basicScript;

import org.openqa.selenium.chrome.ChromeDriver;

public class Methods {

	public static void main(String[] args) {
		ChromeDriver driver = new ChromeDriver();
		driver.get("http://127.0.0.1:5502/dummy.html");
		
//		driver.manage().window().maximize();
		driver.manage().window().fullscreen();
		
		System.out.println(driver.getTitle());
		System.out.println(driver.getCurrentUrl());
		System.out.println(driver.getPageSource());
		
		
		
	}

}
