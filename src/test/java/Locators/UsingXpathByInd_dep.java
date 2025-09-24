package Locators;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class UsingXpathByInd_dep {

	public static void main(String[] args) throws InterruptedException {
		// launch the browser 
		
		WebDriver driver = new ChromeDriver();
		
		// maximize the window 
		 driver.manage().window().maximize();

		 // navigate to the application 
		 driver.get("https://www.flipkart.com/");
		 
		 // identify search button and pass the text and click on it 
		 
		 driver.findElement(By.name("q")).sendKeys("toys" + Keys.ENTER);
		 
		 Thread.sleep(3000);
	       
		 //identify the element 
		  
		WebElement text = driver.findElement(By.xpath("//a[contains(text(),'KOBBET p')]/../a[@class=\"DMMoT0\"]/div/div[@class=\"Nx9bqj\"]"));
		 
		 Thread.sleep(3000);
		 
		 System.out.println(text.getText());
		 
		 //close the browser 
		 driver.quit();
	}

}
