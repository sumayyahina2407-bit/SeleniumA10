package Xpath;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class UsingXpathByGroupIndexing {

	public static void main(String[] args) throws InterruptedException {
		//launch the browser 
		WebDriver driver = new ChromeDriver();
		
		// maximize the window 
		
		driver.manage().window().maximize();
		
		// navigate to the application 
		
		driver.get("https://www.facebook.com/");
		
		// identify the username by using group indexing 
		
		driver.findElement(By.xpath("(//input)[3]")).sendKeys("selenium");
		
		// identify the passwprd by using group indexing
		driver.findElement(By.xpath(("(//input)[4]"))).sendKeys("12345");
		
		//identify the login button and click on it 
		
		driver.findElement(By.xpath("//button")).click();
		
		Thread.sleep(3000);
		
		driver.quit();
	}

}
