package UsingActionClass;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class HandlingMouseAction_RightClick {
	
     public static void main(String[] args) throws InterruptedException {
		
    	 // launch the browser 
    	 
    	 WebDriver driver = new ChromeDriver();
    	 
    	 // maximize the window 
    	 driver.manage().window().maximize();
    	 
    	 // implicit wait 
    	 driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    	 
    	 // navigate to an application 
    	 driver.get("https://demo.guru99.com/test/simple_context_menu.html");
    	 
    	 // identify the right click element 
    	 WebElement rightclick = driver.findElement(By.xpath("//span[text()='right click me']"));
    	 
    	 
    	 // create action class 
    	 Actions act = new Actions(driver);
    	 
    	 // right click action 
    	 act.contextClick(rightclick).perform();
    	 
    	 act.click(rightclick).perform();
    	 
    	 // refresh
    	 driver.navigate().refresh();
    	 
    	 // identify double click element 
    	WebElement doubleC = driver.findElement(By.xpath("//button[text()='Double-Click Me To See Alert']"));
    	
    	// double click action 
    	act.doubleClick(doubleC).perform();
    	
    	Thread.sleep(3000);
    	
    	// close the browser 
    	driver.quit();
	}

}
