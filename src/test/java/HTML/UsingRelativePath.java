package HTML;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class UsingRelativePath {


	public static void main(String[] args) throws InterruptedException {
		// launch the browser 
		WebDriver driver = new ChromeDriver();
		
		// maximize the browser 
		driver.manage().window().maximize();
		
		//navigate to an application 
		 driver.get("file:///C:/Users/redhi/OneDrive/Desktop/SampleLoginWebPage.html");
		
		 //identify the username text fields and pass the text
          driver.findElement(By.xpath("//input[1]")).sendKeys("selenium");
          
          // identify the password text field and pass the text 
          driver.findElement(By.xpath("//input[2]")).sendKeys("abcd");
          
          // identify the forgotten password and click on it 
           
          driver.findElement(By.xpath("//a")).click();
          Thread.sleep(3000);
          
          // close the browser 
          driver.quit();
	}

}
