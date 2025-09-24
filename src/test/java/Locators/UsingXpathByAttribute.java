package Locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class UsingXpathByAttribute {

	public static void main(String[] args) throws InterruptedException {
		// launch the browser 
		WebDriver driver= new ChromeDriver();
		
		// maximize the browser 
		driver.manage().window().maximize();
		
		// navigate to the browser 
		driver.get("https://www.facebook.com/");
		
		// identify the user tf and pass the text 
		 driver.findElement(By.xpath("//input[@autofocus=\"1\"]")).sendKeys("selenium");
		 
		 // identify the password tf and pass the text 
		  driver.findElement(By.xpath("//input[@placeholder=\"Password\"]")).sendKeys("1234");
		  
		  // identify the login button and click on it 
		  
		  driver.findElement(By.xpath("//button[@type=\"submit\"]")).click();
		  Thread.sleep(3000);
		  
		  // close the browser 
		  driver.quit();
		  

	}

}
