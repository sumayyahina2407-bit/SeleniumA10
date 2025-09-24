package Locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class UsingPartialLink {

	public static void main(String[] args) throws InterruptedException {
		// launch the browser 
		WebDriver driver = new ChromeDriver();
		
		// maximize the window 
		 driver.manage().window().maximize();
		 
		 // navigate to the application 
		  driver.get("https://demowebshop.tricentis.com/"); 
		  
		  //identify the log in link and click on it 
		  driver.findElement(By.partialLinkText("Log")).click();
		  
		  Thread.sleep(10000);
              
		  // close the browser 
		  
		  driver.quit();
	

}
}