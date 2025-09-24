package UtilizingTakeScreenshot;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Task {

	public static void main(String[] args) throws IOException, InterruptedException {
		// // launch the browser 
		WebDriver driver = new ChromeDriver();
		
		// maximize the window 
		driver.manage().window().maximize();
		
		// implicit wait 
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
		// navigate to an application 
		driver.get("https://www.myntra.com/");
		
		// find the mouse over element 
		WebElement women = driver.findElement(By.linkText("WOMEN"));
		
		// mouse over action 
		Actions act = new Actions(driver);
		
		act.moveToElement(women).perform();
		
		WebElement shoes = driver.findElement(By.linkText("Sports Shoes & Floaters"));
		
		act.click(shoes).perform();
		
		// dropdown 
		
		WebElement dd = driver.findElement(By.xpath("//div[@class=\"sort-sortBy\"]"));
		
		Thread.sleep(3000);
		

		
		act.moveToElement(dd).perform();
		
	WebElement sortby = driver.findElement(By.xpath("(//label[@class=\"sort-label \"])[2]"));
	
	act.click(sortby).perform();
		
		
		
		Thread.sleep(3000);
		
		// take screenshot of the page 
				TakesScreenshot ts = (TakesScreenshot)driver;
				File scr = ts.getScreenshotAs(OutputType.FILE);
				File dest = new File("./myntra/shoes.png");
				FileUtils.copyFile(scr, dest);
				
				Thread.sleep(3000);
		
		//scroll to the element and fetch the price 
		
		WebElement ele = driver.findElement(By.xpath("(//h3[text()='Red Tape']/../div[@class=\"product-price\"])[1]"));
		
		
		Thread.sleep(3000);
		
		System.out.println(ele.getText());
		
		// close the browser 
		
		driver.quit();
		
		
		

	}

}
