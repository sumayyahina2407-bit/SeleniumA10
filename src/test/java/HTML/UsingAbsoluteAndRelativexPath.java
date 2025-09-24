package HTML;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class UsingAbsoluteAndRelativexPath {

	public static void main(String[] args) throws InterruptedException {
		// launch the browser 
		WebDriver driver = new ChromeDriver(); 
		
		// maximize the window 
		driver.manage().window().maximize();
		 
		// navigate to the browser 
		 driver.get("file:///C:/Users/redhi/OneDrive/Desktop/SampleLoginWebPage.html");
		 Thread.sleep(3000);
		  
		  // identify username test field 
		 WebElement un = driver.findElement(By.xpath("./html/body/input[1]"));
		 un.sendKeys("selenium");
		 Thread.sleep(3000);
		 
		 // identify password test field 
		WebElement pwd = driver.findElement(By.xpath("./html/body/input[2]"));
		pwd.sendKeys("abcd123");
		 Thread.sleep(3000);
		 
		
		// identify forgotten password link using relative x path 
		 
		 driver.findElement(By.xpath("//a")).click();
		 
		 Thread.sleep(3000);
		 
		 // close the browser 
		 driver.quit();
	}

}
