package JavaScriptExecutor;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ClickonTheElementUsingJSE {

	public static void main(String[] args) throws InterruptedException {
		//  //launch the browser 
		WebDriver driver = new ChromeDriver();
		
		// maximize the window 
		driver.manage().window().maximize();
		
		// implicit wait 
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
		// navigate to an application 
				driver.get("https://www.facebook.com/");
				
				// find the text field and pass the text 
				WebElement us = driver.findElement(By.id("email"));
				WebElement login = driver.findElement(By.name("login"));
				
				JavascriptExecutor js = (JavascriptExecutor)driver;
				js.executeScript("arguments[0].value=arguments[1]", us,"selenium");
				Thread.sleep(3000);
				
				js.executeScript("arguments[0].click()", login);
				
				Thread.sleep(5000);
				
				// close the browser 
				driver.quit();

	}

}
