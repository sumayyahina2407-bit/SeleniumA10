package Locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class UsingIsSelected {

	public static void main(String[] args) throws InterruptedException {
		//
		WebDriver driver = new ChromeDriver();
		
	   driver.manage().window().maximize();
         
	   driver.get("https://demowebshop.tricentis.com/");
	   
	   Thread.sleep(3000);
	   
	   WebElement button = driver.findElement(By.id("pollanswers-1"));
	   
	    button.click();
	    
	    Thread.sleep(3000);
	    
	    if(button.isSelected()) {
	    	
	    	System.out.println("button is selected");
	    }
	    else {
	    	System.out.println("button is not selected");
	    }
	    
	    driver.quit();
	}
	

}
