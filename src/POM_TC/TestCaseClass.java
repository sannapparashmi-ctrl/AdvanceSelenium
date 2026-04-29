package POM_TC;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;


public class TestCaseClass {
	WebDriver driver;
@Test
@Parameters("browserName")
public void login(String browserName) {
	if(browserName.equals("chrome")) {
		driver= new ChromeDriver();
		System.out.println("The "+browserName+" is launched");
	}else if(browserName.equals("firefox")) {
		driver= new FirefoxDriver();
		System.out.println("The "+browserName+" is launched");
	}
	System.out.println(Thread.currentThread());
	driver.get("https://practicetestautomation.com/practice-test-login/");
	WebElement usernameTf = driver.findElement(By.id("username"));
	WebElement passwordTf = driver.findElement(By.id("password"));
	WebElement submitBtn = driver.findElement(By.id("submit"));
	usernameTf.sendKeys("student");
	passwordTf.sendKeys("password123");
	submitBtn.click();
	driver.quit();
	
}
}
