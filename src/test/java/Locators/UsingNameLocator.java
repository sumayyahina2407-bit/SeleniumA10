package Locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class UsingNameLocator {
	public static void main(String[]args) throws InterruptedException {

	// launch the browser 
	
	WebDriver driver = new ChromeDriver();
	
	//maximize the browser 
	
	driver.manage().window().maximize();
	
	//navigate to the application 
	
	driver.get("https://demoapps.qspiders.com/ui?scenario=1");
	
	Thread.sleep(20000);
	
	// identify the name tf and pass the text 
	
	driver.findElement(By.name("name")).sendKeys("sumayya");
	
	// identify the email tf and pass the text 
	
	driver.findElement(By.name("email")).sendKeys("1234@gmail.com");
	
	// identify the password tf and pass the text 
	
	driver.findElement(By.name("password")).sendKeys("abcd123");
	
	// identify the register button 
	
	//driver.findElement(By.className("disabled:cursor")).click();
	Thread.sleep(3000);
	
   // close the browser 
	
	driver.quit();
	
}
}
