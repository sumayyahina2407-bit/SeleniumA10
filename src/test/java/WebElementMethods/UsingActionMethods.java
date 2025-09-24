package WebElementMethods;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class UsingActionMethods {

	public static void main(String[] args) throws InterruptedException {
		// //Launch the browser
		WebDriver driver=new ChromeDriver();
		
		//maximize the window
		driver.manage().window().maximize();
		
		//Navigate to an application
		driver.get("https://demowebshop.tricentis.com/");
		
		// identify the search tf  by using sendkeys and clear action
		
		WebElement search = driver.findElement(By.name("q"));
		
		search.sendKeys("mobile");
		 Thread.sleep(1000);
		
		search.clear();
		
		 Thread.sleep(2000);
		search.sendKeys("computer");
		
		 // identify the search button and use submit 
		driver.findElement(By.xpath("//input[@type=\"submit\"]")).submit();
		
		 Thread.sleep(3000);
		 
		  //Identify check box 
            driver.findElement(By.id("As")).click();
            
            driver.findElement(By.id("Isc")).click();
            
            driver.findElement(By.id("Sid")).click();
            
            Thread.sleep(3000);
            
            // identify the search button and click on it 
            
            driver.findElement(By.xpath("//input[@class=\"button-1 search-button\"]")).click();
            
            Thread.sleep(5000);
            
            //close the browser 
            
            driver.quit();

	}

}
