package dataDrivenTesting;

import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Properties;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class LaunchingBrowseExcelProp {

	public static void main(String[] args) throws Throwable {
	XSSFWorkbook book = new XSSFWorkbook();
	XSSFSheet sheet = book.createSheet("user data");
	XSSFRow row = sheet.createRow(0);
	XSSFCell cell = row.createCell(0);
	cell.setCellValue("Rashmi");
	XSSFCell cell1 = row.createCell(1);
	cell1.setCellValue("psw@123");
	FileOutputStream fos = new FileOutputStream("C:\\Users\\sanna\\OneDrive\\Desktop\\SingleData.xlsx");
	book.write(fos);
	
	Properties prop = new Properties();
	prop.setProperty("url", "https://webdriveruniversity.com/Login-Portal/index.html");
	FileOutputStream fo = new FileOutputStream("./propfile.properties");
	prop.store(fo, "Url");
	
	String url = prop.getProperty("url");
	WebDriver driver = new ChromeDriver();
	driver.get(url);
	Thread.sleep(2000);
	String usn = cell.getStringCellValue();
	String psw = cell1.getStringCellValue();
	
	WebElement userName = driver.findElement(By.id("text"));
	userName.sendKeys(usn);
	Thread.sleep(2000);

	WebElement password = driver.findElement(By.id("password"));
	password.sendKeys(psw);
	Thread.sleep(2000);
	WebElement submit = driver.findElement(By.xpath("//button[@type='submit']"));
	submit.click();
	
	book.close();
	fos.close();
	fo.close();
	driver.quit();
	
	
	
		
	}

}
