package Xpath;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class UsingXpathByText {

	public static void main(String[] args) throws InterruptedException {
		
		// launch the browser 
		WebDriver driver = new ChromeDriver(); 
		
		// maximize the browser 
		
		driver.manage().window().maximize();
		
		// navigate to an application 
	
		
		driver.get("https://www.facebook.com/"); 
		
		// identify the header by using relative x path  and print the text 
		WebElement header = driver.findElement(By.xpath("//h2"));
		System.out.println(header.getText());
		
		
		// identify the un tf by using xpath by attribute and pass the text 
		
		driver.findElement(By.xpath("//input[@data-testid=\"royal-email\"]")).sendKeys("selenium");
		
		// identify the pswd tf by using xpath by attribute and pass the text
		
		driver.findElement(By.xpath("//input[@placeholder=\"Password\"]")).sendKeys("1234");
		
		
		// identify the log in button by using xpath by text and click on it 
		
		driver.findElement(By.xpath("//button[text()=\"Log in\"]")).click();
		
		Thread.sleep(3000);

		//close the browser 
		driver.quit();
		
	}

}
