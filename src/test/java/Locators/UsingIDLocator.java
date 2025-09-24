package Locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class UsingIDLocator {

	public static void main(String[] args) throws InterruptedException {
		// launch the browser 
		
		WebDriver driver = new ChromeDriver();
		
		// maximize the window 
		driver.manage().window().maximize();
		
		// navigate to an app
		driver.get("https://www.facebook.com/");
		
		//identify the username tf and pass the text 
		
		driver.findElement(By.id("email")).sendKeys("selenium");
		
		//identify password tf and pass the text 
		
		driver.findElement(By.id("pass")).sendKeys("abcd");
		
		// identify the lodin button and click on it 
		
		driver.findElement(By.name("login")).click();
		Thread.sleep(3000);
		
		
		//close the browser 
		driver.quit();

	}

}
