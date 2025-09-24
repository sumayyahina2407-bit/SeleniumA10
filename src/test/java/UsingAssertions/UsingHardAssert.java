package UsingAssertions;

import static org.testng.Assert.assertNull;
import static org.testng.Assert.fail;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.FindBy;
import org.testng.Assert;
import org.testng.annotations.Test;

public class UsingHardAssert {
	
	@Test 
	public void hardAssert() {
		
		//launch the browser 
		WebDriver driver = new ChromeDriver();
		
		//maximize the window 
		driver.manage().window().maximize();
		
		//implicit wait 
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
		//navigate the application 
		driver.get("https://www.flipkart.com/");
		
	//	if(driver.getTitle().contains("Online Shopping Site for Mobiles, ")) {
	//		System.out.println("Test Pass");
			
	//	}
	//	else {
		//	System.out.println("test fail");
	//	}
		
		//Using HardAssert 
		//Assert.assertEquals(driver.getTitle(), "Online Shopping Site for Mobiles, Electronics, Furniture, Grocery, Lifestyle, Books & More. Best Offers!");
		
		Assert.assertTrue(driver.getTitle().contains("Online Shopping Site for Mobiles, Electronics, "));
		
		WebElement search = driver.findElement(By.name("q"));
		
		Assert.assertNotNull(search);
		
		// fail the Test script 
		fail();
		
		
		//close the browser 
		driver.quit();
	}
	
	

}
