package Synchronization;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import net.bytebuddy.description.modifier.Visibility;

public class UsingExpliciteWait {

	public static void main(String[] args) throws InterruptedException  {
	     // launch the browser 
		
		WebDriver driver = new ChromeDriver();
		
		// maximize the window 
		
		driver.manage().window().maximize();
		
		// implicite wait 
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(70));
		
		// navigate to the application 
		
		driver.get("https://shoppersstack.com/");
		
		  
		// identify the login button 
		
		WebElement element = driver.findElement(By.id("loginBtn"));
		
		// explicite wait statement 
		
		   WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(35));
		   
		   wait.until(ExpectedConditions.visibilityOf(element));
		   
		   
		   element.click();
		   
		   // title contain 
		   
		   wait.until(ExpectedConditions.titleContains("ShoppersStack | Login"));
		   
		   System.out.println("got the title");
		   
		   
		   // identify the email tf and pass the text 
		   
		   driver.findElement(By.id("Email")).sendKeys("selenium@");
		   
		   
		   // identify the password tf and pass the text 
		   
		   driver.findElement(By.id("Password")).sendKeys("123456789");
		   
		   
		   // verify login button is clickable 
		   
		   WebElement login = driver.findElement(By.id("Login"));
		   
		   wait.until(ExpectedConditions.elementToBeClickable(login));
		   
		   login.click();
		   
		   Thread.sleep(3000);
		   
		   // close the browser 
		   
		   driver.quit();
	}

}
