package POM;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class FbLongin {

	public static void main(String[] args) throws InterruptedException {
		// launch the browser 
		WebDriver driver = new ChromeDriver();
		
	//maximize the window 
		driver.manage().window().maximize();
		
		//implicit wait 
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
		//navigate to an application 
		driver.get("https://demoapps.qspiders.com/ui?scenario=1");
		Thread.sleep(3000);
		LoginPomPage l = new LoginPomPage(driver);
		
		driver.navigate().refresh();
		
		l.getName().sendKeys("selenium");
		Thread.sleep(3000);
		l.getEmail().sendKeys("selenium@gmail.com");
		Thread.sleep(3000);
		l.getPassTf().sendKeys("Abc@123");
		Thread.sleep(3000);
		l.getReg().click();
		Thread.sleep(5000);
		
		// close the browser 
		driver.quit();

	}

}
