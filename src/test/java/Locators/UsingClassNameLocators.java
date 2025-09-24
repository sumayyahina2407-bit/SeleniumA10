package Locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class UsingClassNameLocators {

	public static void main(String[] args) throws InterruptedException {
		// // launch the browser 
		
		WebDriver driver = new ChromeDriver();
		
		//maximize the browser 
		
		driver.manage().window().maximize();
		
		//navigate to the application 
		
		driver.get("https://www.facebook.com/");
		
		// identify the username tf and pass the text 
		
		driver.findElement(By.className("inputtext")).sendKeys("sele");
		
		// identify the password tf and pass the text 
		
		driver.findElement(By.className("_9npi")).sendKeys("1234");
		
		// identify the login button and click on it 
		
		driver.findElement(By.className("_4jy1")).click();
		
		Thread.sleep(20000);
		// close the browser 
		driver.quit();
	}

}
