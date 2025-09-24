package Locators;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class UsingXpathByInd_dep2 {

	public static void main(String[] args) throws InterruptedException {
		// // launch the browser 
		
		WebDriver driver = new ChromeDriver();
		
		// maximize the window 
		 driver.manage().window().maximize();

		 // navigate to the application 
		 driver.get("https://www.amazon.com/");
		 
		 // identify search button and pass the text and click on it 
		 
		 driver.findElement(By.name("q")).sendKeys("laptop" + Keys.ENTER);
		 
		 Thread.sleep(3000);
	       
		 //identify the element and click on it 
		 
		 driver.findElement(By.xpath("//span[contains(text(),'HP C')]/../../../../div[@class=\"puisg-row\"]/div/div/div[contains(@data-cy,'s')]/div/span[contains(@class,\"a-color-b\")]")).click();
		 
		 Thread.sleep(30000);
		 
		 driver.quit();

	}

}
