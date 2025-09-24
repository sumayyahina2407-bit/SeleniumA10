package JavaScriptExecutor;




import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.opentelemetry.exporter.logging.SystemOutLogRecordExporter;


public class HandleScrollBar {

	public static void main(String[] args) throws InterruptedException {
		// launch the browser 
		WebDriver driver = new ChromeDriver();
		
		// maximize the window 
		driver.manage().window().maximize();
		
		// implicit wait 
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
		// navigate to an app
		driver.get("https://www.amazon.in/");
		
		// scroll the webpage using hardcorded coordinate 
		// step 1 : downcast JSE with WD ref variable 
		JavascriptExecutor js = (JavascriptExecutor)driver;
		
		// step 2 : execute java script code 
		js.executeScript("window.scrollBy(0,1000)");
		
		Thread.sleep(3000);
		
		// scroll the webpage using element coordinate 
		
		WebElement ele = driver.findElement(By.xpath("//a[@aria-label=\"Amazon India Home\"]"));	
		int xaxis = ele.getLocation().getX();
		int yaxis = ele.getLocation().getY();
		
	//	js.executeScript("window.scroll.By("+ xaxis +","+ yaxis +")");
		
		// scroll the webpage using element ref variable 
		 
	//	js.executeScript("argument[0].scrollIntoView(true)",ele);
	     
		// scroll till bottom of the webpage 
		js.executeScript("window.scrollBy(0,document.body.scrollHeight)");
			
		Thread.sleep(3000);
		
		// scroll till top of the webpage 
		js.executeScript("window.scrollBy(0,-document.body.scrollHeight)");
		Thread.sleep(3000);
		
		// close the browser 
		driver.quit();
		
	

	}

}
