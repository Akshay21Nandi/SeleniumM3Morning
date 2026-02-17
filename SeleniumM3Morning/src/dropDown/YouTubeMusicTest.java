package dropDown;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class YouTubeMusicTest {

    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://www.youtube.com");
        driver.manage().window().maximize();

        WebElement searchBox = driver.findElement(By.xpath("//input[@name='search_query']"));
        searchBox.sendKeys("Kesariya song");
        searchBox.submit();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

        WebElement firstVideo = wait.until(
            ExpectedConditions.elementToBeClickable(
                By.xpath("(//ytd-video-renderer//a[@id='video-title'])[1]")
            )
        );
        firstVideo.click();

        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//button[contains(@class,'ytp-play-button')]")));

        WebElement playPauseBtn = driver.findElement(
                By.xpath("//button[contains(@class,'ytp-play-button')]"));

        playPauseBtn.click(); // Pause
        Thread.sleep(3000);
        playPauseBtn.click(); // Play

        driver.quit();
    }
}
