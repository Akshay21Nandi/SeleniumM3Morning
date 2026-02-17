package basicScript;



import org.openqa.selenium.Dimension;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ResizeTheBrowser {

	public static void main(String[] args) throws InterruptedException {
	   WebDriver driver = new ChromeDriver();
	   driver.manage().window().maximize();
	   Thread.sleep(2000);
	   //Resize the browser
	   Dimension d=new Dimension(300,400);
	   driver.manage().window().setSize(d);
	   //Drag the browser
	   Thread.sleep(2000);
	   Point p = new Point(500,600);
	   driver.manage().window().setPosition(p);
	   

	}

}
