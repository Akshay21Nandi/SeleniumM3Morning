package dataDrivenTesting;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.List;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class AllLinksInsideExcel {

	public static void main(String[] args) throws IOException {
		FileInputStream fis = new FileInputStream("./Excel/DDT_Data1.xlsx");
		XSSFWorkbook book = new XSSFWorkbook(fis);
		XSSFSheet sheet = book.createSheet("Flipkart links");
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.flipkart.com");
		List<WebElement> eles = driver.findElements(By.xpath("//a"));
		for(int i=0;i<eles.size();i++) {
		XSSFRow row= sheet.createRow(i);
		XSSFCell cell = row.createCell(0);
		WebElement ele= eles.get(i);
		String value = ele.getAttribute("href");
		cell.setCellValue(value);
		}
	    FileOutputStream fos = new FileOutputStream("./Excel/DDT_Data1.xlsx");
	    book.write(fos);
	    book.close();
	    fis.close();
	    fos.close();
	    driver.close();

	}

}
