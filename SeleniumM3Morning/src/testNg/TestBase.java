package testNg;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public class TestBase {
    WebDriver driver;
    @BeforeMethod
    public void setUp()
    {
    	driver = new ChromeDriver();
    	driver.manage().window().maximize();
    	driver.get("https://www.facebook.com");
    }
    @AfterMethod
    public void tearDown() throws InterruptedException
    {
      Thread.sleep(2000);
      driver.quit();
    }
}
