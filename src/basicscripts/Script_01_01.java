package basicscripts;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Script_01_01 {

	public static void main(String[] args) throws InterruptedException {
    WebDriver driver = new ChromeDriver();
    driver.get("https://webdriveruniversity.com/Contact-Us/contactus.html");
    Thread.sleep(2000); 
    WebElement fnTf = driver.findElement(By.name("first_name"));
     fnTf.sendKeys("Rashmi");
     Thread.sleep(2000); 
     WebElement snTf = driver.findElement(By.name("last_name"));
     snTf.sendKeys("Sannappa");
     Thread.sleep(2000); 
     WebElement emailTf = driver.findElement(By.name("email"));
     emailTf.sendKeys("sannappa.rashmi@gmail.com");
     Thread.sleep(2000); 
     WebElement rstButtn = driver.findElement(By.className("contact_button"));
     rstButtn.click();
     Thread.sleep(2000); 
   
     
	}

}
