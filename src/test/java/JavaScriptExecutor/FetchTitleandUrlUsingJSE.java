package JavaScriptExecutor;

import java.time.Duration;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class FetchTitleandUrlUsingJSE {

	public static void main(String[] args) throws InterruptedException {
		 //launch the browser 
		WebDriver driver = new ChromeDriver();
		
		// maximize the window 
		driver.manage().window().maximize();
		
		// implicit wait 
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
		// NAVIGATE TO AN APPLICATION 
		driver.get("https://www.flipkart.com/");
		
		Thread.sleep(3000);
		
		// fetch the title and URL
		
		JavascriptExecutor js = (JavascriptExecutor)driver ;
		
		System.out.println(js.executeScript("return document.title"));
		System.out.println(js.executeScript("return document.URL"));
		
		// refresh the webpage 
		js.executeScript("history.go(0)");
		
		Thread.sleep(3000);
		
		// close the browser 
		driver.quit();

	}

}
