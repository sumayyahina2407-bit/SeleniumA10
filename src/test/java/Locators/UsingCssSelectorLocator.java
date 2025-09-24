package Locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class UsingCssSelectorLocator {

	public static void main(String[] args) throws InterruptedException {
		// launch the browser 
				WebDriver driver = new ChromeDriver();
				
				// maximize the window 
				 driver.manage().window().maximize();
				 
				 // navigate to the application 
				  driver.get("https://demowebshop.tricentis.com/"); 
				  
				  // IDENTIFY THE SEARCH TF AND PASS THE TEXT 
				  
				  driver.findElement(By.cssSelector("input[value=\"Search store\"]")).sendKeys("mobile");
				  Thread.sleep(3000);
				  
				  // identify the search button and click on it 
				  
				  driver.findElement(By.cssSelector("input[type=\"submit\"]")).click();
				  
				  Thread.sleep(3000);
				  
				  // close the browser 
				  driver.quit();

	}

}
