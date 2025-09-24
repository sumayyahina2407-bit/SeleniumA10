package UtilizingTakeScreenshot;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

public class ScreenshotOfWebpage {

	public static void main(String[] args) throws InterruptedException, IOException {
		// launch the browser 
		WebDriver driver = new ChromeDriver();
		
		// maximize the window 
		driver.manage().window().maximize();
		
		// implicit wait 
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
		// navigate to an app 
		
		driver.get("https://www.swiggy.com/restaurants");
		
		Thread.sleep(3000);
		
		// Take Screenshot of the webpage 
		// step 1 : Downcast takesscreenshot <<i>> with webdriver<<i>> ref variable 
		
		TakesScreenshot ts = (TakesScreenshot)driver;
		
		// step 2 : take Screenshot and store it in temp file 
		File scr = ts.getScreenshotAs(OutputType.FILE);
		
		// step 3 : create a new empty file 
		File dest = new File("./Screenshot/swiggy.png");
		
		// step 4 : copy the screenshot from src to dest 
	    FileHandler.copy(scr, dest);
	     
	     // close the browser 
	     driver.quit();
		

	}

}
