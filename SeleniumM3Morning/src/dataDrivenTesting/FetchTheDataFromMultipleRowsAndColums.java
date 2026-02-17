package dataDrivenTesting;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class FetchTheDataFromMultipleRowsAndColums {

	public static void main(String[] args) throws IOException {
		FileInputStream fis = new FileInputStream("./Excel/DDT_Data1.xlsx");
		XSSFWorkbook book = new XSSFWorkbook(fis);
		XSSFSheet sheet = book.getSheet("sheet1");
		int LastRow = sheet.getLastRowNum();
		for(int i=0;i<LastRow;i++) {
			XSSFRow row= sheet.getRow(i);
			long lastCol=row.getLastCellNum();
			for(int j=0;j<lastCol;j++) {
			XSSFCell cell = row.getCell(j);
			System.out.println(cell.getStringCellValue());
			}
	}
			System.out.println();
		book.close();
		fis.close();

	}

}
