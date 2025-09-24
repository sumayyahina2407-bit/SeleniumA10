package UsingAssertions;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class UsingSoftAssert {
	@Test
	public void softAssert() {
		
		//launch the browser 
		WebDriver driver = new ChromeDriver() ;
		
		//maximize the window 
		driver.manage().window().maximize();
		
		//implicit wait 
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
		//navigate the application 
		driver.get("https://www.flipkart.com/");
		
		// Using SoftAssert 
		SoftAssert s = new SoftAssert();
		s.assertNotEquals(driver.getCurrentUrl(), "facebook");
		s.assertNull(driver);
		s.assertFalse(driver.getTitle().contains("online"));
		
		
		
		//close the browser 
		driver.quit();
		
		s.assertAll();
	}
	

}
