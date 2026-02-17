package basicScript;

import org.openqa.selenium.chrome.ChromeDriver;

public class LaunchChrome1 {

	public static void main(String[] args){
		ChromeDriver driver = new ChromeDriver();
		driver.get("http://127.0.0.1:5502/dummy.html");
		driver.get("http://www.facebook.com");
//		Thread.sleep(2000);
//       driver.close();
//       driver1.close();
//        driver.quit();
       
	}

}
 