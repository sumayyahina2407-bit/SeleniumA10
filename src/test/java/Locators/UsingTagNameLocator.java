package Locators;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class UsingTagNameLocator {

	public static void main(String[] args) throws InterruptedException {
		// launch the browser 
		
				WebDriver driver = new ChromeDriver();
				
				//maximize the browser 
				
				driver.manage().window().maximize();
				
				//navigate to the application 
				
				driver.get("https://demowebshop.tricentis.com/");
				
				// identify all the links 
				
				List<WebElement> links = driver.findElements(By.tagName("a")); 
				
				Thread.sleep(20000);
				
				// print the links 
				for(WebElement ele : links) {
					
                System.out.println(ele.getText());
	}
             // closing the browser 
				driver.quit();
}
}
