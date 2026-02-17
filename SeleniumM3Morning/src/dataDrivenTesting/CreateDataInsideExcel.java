package dataDrivenTesting;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class CreateDataInsideExcel {

	public static void main(String[] args) throws IOException {
		FileInputStream fis = new FileInputStream("./Excel/DDT_Data1.xlsx");
		XSSFWorkbook book = new XSSFWorkbook(fis);
		XSSFSheet sheet = book.createSheet("Alex_Data");
		XSSFRow row= sheet.createRow(0);
		XSSFCell cell = row.createCell(0);
	    cell.setCellValue("Coal");
	    FileOutputStream fos = new FileOutputStream("./Excel/DDT_Data1.xlsx");
	    book.write(fos);
	    book.close();
	    fis.close();
	    fos.close();
	}

}
