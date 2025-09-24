package HandlingFrame;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandlingFrameUsingIdValue {

	public static void main(String[] args) throws InterruptedException {
		//launch the browser 
		WebDriver driver = new ChromeDriver();
		
		// maximize the window 
		driver.manage().window().maximize();
		
		// implicit wait 
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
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
		
		// identify quit icon 
		driver.findElement(By.xpath("//h2[text()='Login']/following-sibling::i")).click();
		
		// switch to main page 
		driver.switchTo().defaultContent();
		Thread.sleep(3000);
		
		//fetch the review text 
		System.out.println(driver.findElement(By.linkText("Reviews")).getText());
		
		// close the browser 
		driver.quit();

	}

}
