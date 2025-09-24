package HandlingPopups;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class TaskPopups {
	

	public static void main(String[] args) throws InterruptedException {
		//launch the browser 
		WebDriver driver = new ChromeDriver(); 
		// maximize the window 
		driver.manage().window().maximize();
		// implicit wait
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
        // navigate to an application 
        driver.get("https://www.makemytrip.com/");
        
        driver.findElement(By.xpath("//span[@data-cy=\"closeModal\"]")).click();
        Thread.sleep(3000);
        
        // identify from tf and pass the text 
        driver.findElement(By.id("fromCity")).sendKeys("Hyderabad");
        Thread.sleep(3000);
        
        driver.findElement(By.xpath("//p[text()='Rajiv Gandhi International Airport']")).click();
        Thread.sleep(3000);
        
        driver.findElement(By.id("toCity")).sendKeys("delhi");
        Thread.sleep(3000);
        
        driver.findElement(By.xpath("//span[text()='New Delhi']")).click();
        Thread.sleep(3000);
        
        driver.findElement(By.xpath("(//p[text()='19'])[1]")).click();
        Thread.sleep(3000);
        driver.findElement(By.xpath("//span[text()='Return']")).click();
        Thread.sleep(3000);
        driver.findElement(By.xpath("(//p[text()='7'])[2]")).click(); 
        Thread.sleep(3000);
        
        driver.quit();
	}

}
