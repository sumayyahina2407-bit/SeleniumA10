package HandlingFrame;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandleFrameUsingIndexAndWebelement {

	public static void main(String[] args) throws InterruptedException {
		//launch the browser 
				WebDriver driver = new ChromeDriver();
				
				// maximize the window 
				driver.manage().window().maximize();
				
				// implicit wait 
				driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(50));
				
				// navigate to an application
				driver.get("https://demoapps.qspiders.com/ui/frames?sublist=0");

				//identify the frame 
				WebElement frame = driver.findElement(By.xpath("//iframe[@class=\"w-full h-96\"]"));
				
				driver.switchTo().frame(frame);
				Thread.sleep(5000);
				
				// identify the username tf and pass the text 
				driver.findElement(By.xpath("//input[@type=\"text\"]")).sendKeys("selenium");
				Thread.sleep(5000);
				
				// identify the password tf 
				driver.findElement(By.id("password")).sendKeys("12345");
				
				// identify and click in login 
				driver.findElement(By.id("submitButton")).click();
				Thread.sleep(5000);
				
				// switch back 
				driver.switchTo().defaultContent();
				
				// quit browser 
				driver.quit();
				
	}

}
