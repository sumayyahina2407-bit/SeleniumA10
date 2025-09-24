package HandlingFrame;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class HandleFrameUsingIndex {

	public static void main(String[] args) throws InterruptedException {
		//launch the browser 
		WebDriver driver = new ChromeDriver();
		
		// maximize the window 
		driver.manage().window().maximize();
		
		// implicit wait 
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		// navigate to an application 
		driver.get("https://www.zomato.com/Restaurents/reviews");
		
		// identify login button and click in it 
		driver.findElement(By.linkText("Log in")).click();
		
		// switch to the frame 
		driver.switchTo().frame("auth-login-ui");
		Thread.sleep(5000);
		
		// identify the phone tf 
		driver.findElement(By.xpath("//input[@type=\"number\"]")).sendKeys("9848827127");
		Thread.sleep(3000);
		
		// identify the create account 
		driver.findElement(By.xpath("//span[@class=\"sc-iGgWBj elhLRJ\"]")).click();
			
				Thread.sleep(3000);
		// fetch the title 
		driver.findElement(By.xpath("//input[@class=\"sc-1yzxt5f-9 eSaBRN\"]")).sendKeys("selenium");
		Thread.sleep(5000);
		
		// quit the frame 
		driver.findElement(By.xpath("//i[@class=\"sc-rbbb40-1 cLEXmC sc-re4bd0-1 bKymEa\"]")).click();
		Thread.sleep(3000);
		// switch to main webpage 
		driver.switchTo().defaultContent();
		
		// close the quit 
		driver.quit();
		

	}

}
