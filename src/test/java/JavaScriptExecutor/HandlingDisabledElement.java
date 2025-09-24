package JavaScriptExecutor;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandlingDisabledElement {

	public static void main(String[] args) throws InterruptedException {
		
       //launch the browser 
		WebDriver driver = new ChromeDriver();
		
		// maximize the window 
		driver.manage().window().maximize();
		
		// implicit wait 
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
		// navigate to an application 
		driver.get("file:///C:/Users/redhi/OneDrive/Desktop/SampleLoginWebPage.html");
		
		// find the disable element 
		WebElement ele = driver.findElement(By.id("user"));
		
		
		// pass the text in disable element 
		// step 1 : downcast 
		
		 JavascriptExecutor js = (JavascriptExecutor)driver;
		 js.executeScript("arguments[0].value=arguments[1]", ele,"selenium");
		 
		 //  find the disabled button 
		 
		 WebElement button = driver.findElement(By.id("login"));
		 
		 js.executeScript("arguments[0].checked=true", button);  // checked= true
		
		Thread.sleep(5000);
		
		button.click();
		
		Thread.sleep(3000);
		// close the browser 
		driver.quit();


	}

}
