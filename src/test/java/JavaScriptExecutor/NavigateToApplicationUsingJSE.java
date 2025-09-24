package JavaScriptExecutor;

import java.time.Duration;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class NavigateToApplicationUsingJSE {

	public static void main(String[] args) throws InterruptedException {
	//  //launch the browser 
			WebDriver driver = new ChromeDriver();
			
			// maximize the window 
			driver.manage().window().maximize();
			
			// implicit wait 
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
			
			// NAVIGATE to an application using JSE 
			
			JavascriptExecutor js = (JavascriptExecutor) driver ;
			
			js.executeScript("window.location=arguments[0]", "https://www.facebook.com/");
			
			Thread.sleep(3000);
			
			driver.quit();

			
	}

}
