package dataDrivenTesting;

import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class WriteSingleExcelData {

	public static void main(String[] args) throws IOException {
    XSSFWorkbook book = new XSSFWorkbook();
    XSSFSheet sheet = book.createSheet("user data");
    XSSFRow row = sheet.createRow(0);
    XSSFCell cell = row.createCell(0);
    cell.setCellValue("Selenium Automation");
    FileOutputStream fos = new FileOutputStream("C:\\Users\\sanna\\OneDrive\\Desktop\\testingData.xlsx");
    book.write(fos);
    book.close();
    fos.close();

	}

}
