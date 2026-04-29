package dataDrivenTesting;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ReadMultipleExcelData {

	public static void main(String[] args) throws IOException {
		FileInputStream fis = new FileInputStream("C:\\Users\\sanna\\OneDrive\\Desktop\\AmazonLinks.xlsx");
		XSSFWorkbook book = new XSSFWorkbook(fis);
		XSSFSheet sheet = book.getSheet("AmazonLinks");
		int lastRowNum = sheet.getLastRowNum();
		System.out.println(lastRowNum);
		for(int r=0; r<=lastRowNum; r++) {
			XSSFRow row = sheet.getRow(r);
			XSSFCell cell = row.getCell(0);
			String value = cell.getStringCellValue();
			System.out.println(r+"\t"+value);
		}
		book.close();
		fis.close();
	}

}
