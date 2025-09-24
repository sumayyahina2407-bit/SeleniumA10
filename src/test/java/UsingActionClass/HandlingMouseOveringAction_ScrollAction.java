package UsingActionClass;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class HandlingMouseOveringAction_ScrollAction {

	public static void main(String[] args) throws InterruptedException {
		//launch the browser 
		WebDriver driver = new ChromeDriver();
		
		// maximize the browser 
		driver.manage().window().maximize();
		
		// implicit wait 
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
		// navigate to an application 
		driver.get("https://www.amazon.in/");
		
		// identify prime button 
		
		WebElement prime = driver.findElement(By.xpath("//span[text()='Prime']"));
		
		// create action class 
		Actions act = new Actions(driver);
		
		// mouse over action 
		
		act.moveToElement(prime).perform();
		
		// click on it 
		act.click(prime).perform();
		
		// scroll action 
		act.scrollByAmount(0,700).perform();
		
		
		// identify the element 
		WebElement button = driver.findElement(By.xpath("//span[contains(text(),'Back to top')]"));
		
		// scroll to the element 
		act.scrollToElement(button).perform();
		
		// act.click(button).perform();
		
		Thread.sleep(5000);
		
		// close the browser 
		driver.quit();

	}

}
