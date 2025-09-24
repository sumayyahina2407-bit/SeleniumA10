package UtilizingTakeScreenshot;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebDriverException;
import org.openqa.selenium.chrome.ChromeDriver;

public class UsingUtilTakeScreenShot {

	public static void main(String[] args) throws IOException, InterruptedException {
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
				File sc = ts.getScreenshotAs(OutputType.FILE);
					
				// step 3 : create a new empty file 
				File dest = new File("./sumayya/swiggy.png");
				
				// copy the file 
				FileUtils.copyFile(sc, dest);
					
				// close the browser 
				driver.quit();

	}

}
