package HandlingPopups;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandlingPromptPopup {

	public static void main(String[] args) throws InterruptedException {
		//launch the browser 
		WebDriver driver = new ChromeDriver();
		
		// maximize the window 
		driver.manage().window().maximize();
		
		//implicit wait 
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
		// navigate to an application 
		driver.get("https://the-internet.herokuapp.com/javascript_alerts");
		Thread.sleep(3000);
		
		// identify the JS prompt button and click on it 
		driver.findElement(By.xpath("//button[text()='Click for JS Prompt']")).click();
		
		 // switch to confirmation popups
		Alert al = driver.switchTo().alert();
		al.sendKeys("selenium");
		Thread.sleep(6000);
		al.accept();
		
		// fetch the result text and print it 
		System.out.println(driver.findElement(By.id("result")).getText());
		
		// close the browser 
		driver.quit();

	}

}
