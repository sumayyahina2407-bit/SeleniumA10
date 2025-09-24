package JavaScriptExecutor;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class TaskDisibledElement {

	public static void main(String[] args) throws InterruptedException {
		  //launch the browser 
		WebDriver driver = new ChromeDriver();
		
		// maximize the window 
		driver.manage().window().maximize();
		
		// implicit wait 
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
		// navigate to an application 
         driver.get("https://demoapps.qspiders.com/ui/button/buttonDisabled?sublist=4");
         
         // find the diable element and click on it 
         
         WebElement check = driver.findElement(By.xpath("//input[@type=\"checkbox\"]"));
         
         JavascriptExecutor js = (JavascriptExecutor)driver;
         js.executeScript("arguments[0].checked=true", check);
         
         Thread.sleep(3000);
         
         Thread.sleep(3000);
         
         check.click();
         
         Thread.sleep(3000);
         
        //  find submit button and click on it 
          driver.findElement(By.id("submitButton")).click();
                 
         Thread.sleep(10000);
         
         driver.quit();
         
	}

}
