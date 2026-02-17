package basicScript;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class XpathText {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.selenium.dev/");
		driver.manage().window().maximize();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//span[text()='Downloads']")).click();
		Thread.sleep(5000);
//		driver.findElement(By.xpath("//a[@class='card-link' and @href='https://www.nuget.org/packages/Selenium.WebDriver']")).click();
		driver.findElement(By.xpath("//a[text()='4.38.0 (October 25, 2025)' and @href='https://www.nuget.org/packages/Selenium.WebDriver']")).click();
		

	}

}
