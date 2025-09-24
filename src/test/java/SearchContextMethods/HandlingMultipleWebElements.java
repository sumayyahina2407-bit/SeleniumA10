 package SearchContextMethods;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandlingMultipleWebElements {

	public static void main(String[] args) {
	   
		//launch the browser 
		WebDriver driver = new ChromeDriver();
		
		//maximize the browser 
		driver.manage().window().maximize();
		
		// navigate to an application 
		driver.get("https://www.facebook.com/");
		
		// identify  all the link 
		
		List<WebElement> links = driver.findElements(By.xpath("//a"));
		
		for(WebElement ele:links) {
			 
			System.out.println(ele.getText());
		}
		
		//CLOSING THE APPLICATION 
		 driver.quit();
		
	}

}
