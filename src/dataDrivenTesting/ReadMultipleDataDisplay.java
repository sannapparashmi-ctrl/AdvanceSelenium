package dataDrivenTesting;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ReadMultipleDataDisplay {

	public static void main(String[] args) throws IOException {
		FileInputStream fis = new FileInputStream("C:\\Users\\sanna\\OneDrive\\Desktop\\TestData.xlsx");
		XSSFWorkbook book = new XSSFWorkbook(fis);
		XSSFSheet sheet = book.getSheet("sheet1");
		
		int lastRowNum = sheet.getLastRowNum();//gives index value
		
			for(int i=0; i<=lastRowNum; i++) {
				XSSFRow row = sheet.getRow(i);
				
			int lastCellNum = row.getLastCellNum();//gives no data present
			
			for(int j=0; j<lastCellNum; j++) {
				XSSFCell cell = row.getCell(j);
				String value = cell.getStringCellValue();
				System.out.print(value+"\t");
			    }
			System.out.println();
		}
 book.close();
 fis.close();
	}

}
