package dataDrivenTesting;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.xssf.streaming.SXSSFRow;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ReadSingleExcelData {

	public static void main(String[] args) throws IOException {
    FileInputStream fis = new FileInputStream("C:\\Users\\sanna\\OneDrive\\Desktop\\TestData.xlsx");
    XSSFWorkbook book = new XSSFWorkbook(fis);
    XSSFSheet sheet = book.getSheet("sheet1");
    XSSFRow row = sheet.getRow(0);
    XSSFCell cell = row.getCell(0);
    String usn = cell.getStringCellValue();
    System.out.println(usn);
    XSSFCell cell1 = row.getCell(1);
    String psw = cell1.getStringCellValue();
    System.out.println(psw);
    book.close();
    fis.close();
    
    
    
    
    
    		
    
	}

}
