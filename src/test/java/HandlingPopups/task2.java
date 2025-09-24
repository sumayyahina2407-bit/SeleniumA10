package HandlingPopups;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.Set;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class task2 {

	public static void main(String[] args) throws IOException, InterruptedException {
		//launch the browser 
		WebDriver driver = new ChromeDriver();
		
		// maximize the window 
		driver.manage().window().maximize();
		
		//implicit wait 
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(70));
		
		//navigate to an application 
		driver.get("https://www.shoppersstack.com/");
		
		//identify the kid and mouse over it 
		
		WebElement kids = driver.findElement(By.id("kids"));
		
		Actions act = new Actions(driver);
		act.moveToElement(kids).perform();
		Thread.sleep(3000);
		
		WebElement tshirt = driver.findElement(By.xpath("//a[text()='T-Shirts']"));
		act.click(tshirt).perform();
		Thread.sleep(3000);
		
		
	       
	    

	}

	}
