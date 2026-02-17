package dataDrivenTesting;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class FetchMultipleData {

	public static void main(String[] args) throws IOException {
		FileInputStream fis = new FileInputStream("./Excel/DDT_Data1.xlsx");
		XSSFWorkbook book = new XSSFWorkbook(fis);
		XSSFSheet sheet = book.getSheet("Sheet1");
		XSSFRow row= sheet.getRow(1);
		System.out.println("usn"+" - "+row.getCell(0).getStringCellValue());
		System.out.println("psw"+" - "+row.getCell(1).getStringCellValue());
		book.close();
		fis.close();

	}

}
