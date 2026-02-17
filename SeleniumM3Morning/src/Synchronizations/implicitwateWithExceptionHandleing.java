package Synchronizations;


	import java.time.Duration;
	import org.openqa.selenium.By;
	import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.chrome.ChromeDriver;

	
	public class implicitwateWithExceptionHandleing {
	    public static void main(String[] args) {

	        WebDriver driver = new ChromeDriver();

	        try {
	            driver.get("https://www.facebook.com");
	            driver.manage().window().maximize();
	            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

	            driver.findElement(By.id("email1")).sendKeys("Admin"); // wrong id
	        }
	        catch (Exception e) {
	            System.out.println("Exception occurred: " + e.getMessage());
	        }
	        finally {
	            driver.quit(); // ALWAYS executes
	        }
	    }
	}


