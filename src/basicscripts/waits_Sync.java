package basicscripts;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class waits_Sync {

	public static void main(String[] args) throws Exception {
     WebDriver driver = new ChromeDriver();
     driver.get("https://demoapps.qspiders.com/ui/progress/element?sublist=2");
     driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
     WebElement element = driver.findElement(By.xpath("//input[@placeholder='Enter time in seconds']"));
     element.sendKeys("2");
     WebElement start = driver.findElement(By.xpath("//button[.='Start']"));
     start.click();
     WebElement newElement = driver.findElement(By.xpath("//p[.='Do you like Automation']"));
     FluentWait<WebDriver> fw = new FluentWait<WebDriver>(driver).withTimeout(Duration.ofSeconds(10)).pollingEvery(Duration.ofSeconds(1)).ignoring(Exception.class) ;
     fw.until(ExpectedConditions.visibilityOf(newElement));
     WebElement dropdown = driver.findElement(By.xpath("//option[.='Select Your Answer']/.."));
     Select s = new Select(dropdown);
     s.selectByValue("yes ");
     //dropdown.click();
     //WebElement yes = driver.findElement(By.xpath("//option[.='Yes']"));
     //yes.click();
     Thread.sleep(2000);
     driver.quit();
     

	}

}
