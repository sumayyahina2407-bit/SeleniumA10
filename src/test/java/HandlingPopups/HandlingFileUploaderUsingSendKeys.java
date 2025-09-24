package HandlingPopups;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandlingFileUploaderUsingSendKeys {

	public static void main(String[] args) throws InterruptedException {
		// launch the browser 
		WebDriver driver = new ChromeDriver();
		// maximize the window 
		driver.manage().window().maximize();
		
		// implicit wait 
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
		// navigate to application 
		driver.get("https://the-internet.herokuapp.com/upload");
		
		//identify the File UPLOAD ELEMENT 
		driver.findElement(By.id("file-upload")).sendKeys("C:\\Users\\redhi\\OneDrive\\Desktop");
		
		Thread.sleep(5000);
		
		driver.quit();

	}

}
