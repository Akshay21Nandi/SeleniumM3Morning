package dataDrivenTesting;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class FatchMultipleDataFromExcel {

	public static void main(String[] args) throws IOException {
		FileInputStream fis = new FileInputStream("./Excel/DDT_Data1.xlsx");
		XSSFWorkbook book = new XSSFWorkbook(fis);
		XSSFSheet sheet = book.getSheet("Flipkart links");
		int LastRow = sheet.getLastRowNum();
		for(int i=0;i<LastRow;i++) {
			XSSFRow row= sheet.getRow(i);
			XSSFCell cell = row.getCell(0);
			System.out.println(i+1+": "+cell.getStringCellValue());
	}
		book.close();
		fis.close();
	}

}
