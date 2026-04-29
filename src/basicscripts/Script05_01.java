package basicscripts;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Script05_01 {
public static void main(String[] args) throws InterruptedException {
	WebDriver driver = new ChromeDriver();
	driver.navigate().to("https://webdriveruniversity.com/Contact-Us/contactus.html");
    WebElement fnTf = driver.findElement(By.name("first_name"));
    fnTf.sendKeys("Rashmi");
    Thread.sleep(2000);
    WebElement resetbtn = driver.findElement(By.className("contact_button"));
    resetbtn.click();

}
}
