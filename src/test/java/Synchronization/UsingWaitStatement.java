package Synchronization;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class UsingWaitStatement {

	public static void main(String[] args) throws InterruptedException {
		// launch the browser 
		 
		WebDriver driver = new ChromeDriver();
		
		// maximize the browser 
		
		driver.manage().window().maximize();
		
		// navigate to the application 
		
		driver.get("https://shoppersstack.com/");
		
		Thread.sleep(20000);
		
		// identify the login button and click on it 
		
		driver.findElement(By.id("loginBtn")).click();
		
		Thread.sleep(3000);
		
		// close the browser 
		
		driver.quit();
		

	}

}
