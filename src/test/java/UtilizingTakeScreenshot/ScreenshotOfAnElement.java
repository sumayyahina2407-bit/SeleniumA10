package UtilizingTakeScreenshot;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ScreenshotOfAnElement {

	public static void main(String[] args) throws IOException {
		
		// launch the browser 
		WebDriver driver = new ChromeDriver();
		
		// maximize the window 
		driver.manage().window().maximize();
		
		// implicit wait 
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
		// navigate to an application 
		driver.get("https://www.flipkart.com/");
          
		//find the element and store it 
		WebElement flipkart = driver.findElement(By.xpath("//img[@title=\"Flipkart\"]"));
		
		// take screenshot of the element 
		
		File scr = flipkart.getScreenshotAs(OutputType.FILE);
		File dest = new File("./element/FK.png");
		FileUtils.copyFile(scr, dest);
		
		// close the browser 
		driver.quit();
	
	}

}
