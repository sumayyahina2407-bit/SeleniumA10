package Xpath;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class UsingXpathByAxes {

	public static void main(String[] args) {
		
		// launch the browser 
		  WebDriver driver = new ChromeDriver();
		  
		  //maximize the window 
		  driver.manage().window().maximize();
		  
		  //navigate to the application 
		  
		  driver.get("https://www.flipkart.com/");
		  
		  // identify search tf and pass the text click on it 
		  
		  driver.findElement(By.name("q")).sendKeys("mobile" + Keys.ENTER);
		  
		  // identify the dynamic element through ancestor and descendant 
		  
		  WebElement price = driver.findElement(By.xpath("//div[contains(text(),'MOTOROLA g05 (Plum Red, 64 GB)')]/ancestor::div[@class=\"tUxRFH\"]/descendant::div[@class=\"Nx9bqj _4b5DiR\"]"));
           System.out.println(price.getText());
           
           // using parent and child axes 
           // //div[text()='MOTOROLA g05 (Plum Red, 64 GB)']/parent::div/parent::div/child::div[@class="col col-5-12 BfVC2z"]/child::div/child::div/child::div[@class="Nx9bqj _4b5DiR"]
           
           //using following sibling and preceding sibling 
           //  //head/link/following-sibling::meta/following-sibling::script/preceding-sibling::link
           
           // close the browser 
           driver.quit();
	}

}
