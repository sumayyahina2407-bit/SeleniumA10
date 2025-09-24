package Locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class UsingLinkTextLocator {

	public static void main(String[] args) throws InterruptedException {
		//launch the browser 
		WebDriver driver = new ChromeDriver();
		
		//maximize the browser 
		
		driver.manage().window().maximize();
		
		// navigate to an application 
		
		driver.get("https://www.facebook.com/");
		
		// identify forgotten password link and click on it 
		driver.findElement(By.linkText("Forgotten password?")).click();
		
		Thread.sleep(2000);
		
		driver.quit();
	}

}
