package Synchronization;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class UsingImplicityWait {

	public static void main(String[] args) throws InterruptedException {
		// launch the browser 
		
		WebDriver driver = new ChromeDriver();
		
		// maximize the window 
		
		driver.manage().window().maximize();
		
		// implicite wait statement 
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		
		// navigate to the app 
		
		driver.get("https://shoppersstack.com/");
		
		// identify the login button and click on it 
		
		driver.findElement(By.id("loginBtn")).click();
		
		Thread.sleep(3000);
		
		
		// close the browser 
		
	driver.quit();

	}

}
