package Synchronization;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;

public class UsingFluentWait {

	public static void main(String[] args) {
		
 // launch the browser 
		WebDriver driver = new ChromeDriver();
		
		// maximize the window 
		driver.manage().window().maximize();
		
		// navigate to an application 
		
		driver.get("https://demowebshop.tricentis.com/");
		
		// implicite wait 
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		
		// identify log in button and click on it 
		driver.findElement(By.xpath("//a[@href=\"/login\"]")).click();
		
		// identify the email tf and pass the text 
		driver.findElement(By.id("Email")).sendKeys("selenium@123");
		
		// identify the password tf and pass the text 
		driver.findElement(By.id("Password")).sendKeys("abcd12345");
		
		// identify the remember me button and click on it 
		WebElement rem = driver.findElement(By.xpath("//label[@for=\"RememberMe\"]/../input[@type=\"checkbox\"]"));
		
		// identify the login button 
		WebElement login = driver.findElement(By.xpath("//input[@value=\"Log in\"]"));
		
		// fluent wait 
		
		FluentWait<WebDriver> wait = new FluentWait<WebDriver>(driver);
		wait.withTimeout(Duration.ofSeconds(20));
		wait.pollingEvery(Duration.ofSeconds(1));
		wait.ignoring(Exception.class);
		
		// condition 
		wait.until(ExpectedConditions.titleContains("Demo Web Shop. Login"));
		
		wait.until(ExpectedConditions.visibilityOf(rem));
		rem.click();
		
		wait.until(ExpectedConditions.elementToBeClickable(login));
		login.click();
		
		// close the browser                              
		driver.quit();
		
		
	}
	

}
