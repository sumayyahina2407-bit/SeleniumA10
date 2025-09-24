package Locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.opentelemetry.exporter.logging.SystemOutLogRecordExporter;

public class UsingValidationMethod {

	public static void main(String[] args) throws InterruptedException {
		// launch the browser 
		
		WebDriver driver = new ChromeDriver();
		
		// maximize the window 
		
		driver.manage().window().maximize();
		
		
		// navigate to the application 
		
		driver.get("https://www.flipkart.com/");
		
		
		// identify the search tf 
		
		WebElement searchTF = driver.findElement(By.name("q"));
		
		
		// VALIDATE THE SEARCH TF 
		if(searchTF.isDisplayed()) {
			
			searchTF.sendKeys("mobile");
		}
		else {
			System.out.println("element is not displayed on the webpage");
		}

		Thread.sleep(3000);
		
		// identify the search button 
		
		WebElement sicon = driver.findElement(By.xpath("//*[name()='svg'][@fill=\"none\"]"));
		
		if(sicon.isEnabled()) {
			
			sicon.click();
		}
		else {
			System.out.println("search icon is not enable on the webpage");
		}
		Thread.sleep(3000);
		
		// click on the checkbox 
		WebElement sbutton = driver.findElement(By.xpath("//div[text()='Apple']/../div[@class=\"XqNaEv\"]"));
if(sbutton.isSelected()) {
			
			System.out.println("sbutton is selected ");
		}
		
		else {
			System.out.println("sbutton is not selected ");
		}
		
		sbutton.click();
		
		
		// check whether the check box is selected 
		Thread.sleep(3000);
		
		if(sbutton.isSelected()) {
			
			System.out.println("sbutton is selected ");
		}
		
		else {
			System.out.println("sbutton is not selected ");
		}
		Thread.sleep(3000);
		
		//close the browser 
		
		driver.quit();
	}

}
