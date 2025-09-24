package HandlingPopups;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandlingChildWindowPopups {

	public static void main(String[] args) throws InterruptedException {
		// launch the browser 
WebDriver driver = new ChromeDriver();
		
		//maximize the window 
		driver.manage().window().maximize();
		
		// implicit wait 
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
		// navigate to an application 
		driver.get("https://www.flipkart.com/");
		
		// identify search tf and pass the text 
		driver.findElement(By.name("q")).sendKeys("mobile" + Keys.ENTER);
		
		// fetching parent window id 
		
		String PWID = driver.getWindowHandle();
		
		// identify the element and click on it 
		driver.findElement(By.xpath("//div[text()='IQOO Z10X 5G (Ultramarine, 128 GB)']")).click();
		
		// fetching all window id 
		Set<String> wids = driver.getWindowHandles();
		
		// iterating the window id 
		for(String s : wids) {
			
			// switch to each window id 
			driver.switchTo().window(s);
			
			// given condition to stop the driver control and perform action 
			
			if(driver.getTitle().contains("IQOO Z10X 5G ( 128 GB Storage, 6 GB RAM )")) {
				
				// click on add to cart button 
				driver.findElement(By.xpath("//button[text()='Add to cart']")).click();
			}
		}
		// switching back to parent window 
		driver.switchTo().window(PWID);
		
		Thread.sleep(3000);
		
		//fetching the parent window title 
		String title = driver.getTitle();
		System.out.println("Title : " +  title );
		
		// close the browser 
		driver.quit();
		

	}

}
