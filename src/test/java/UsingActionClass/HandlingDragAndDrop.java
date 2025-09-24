package UsingActionClass;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class HandlingDragAndDrop {

	public static void main(String[] args) throws InterruptedException {
		 //launch the browser 
		WebDriver driver = new ChromeDriver();
		
		// maximize the browser 
		driver.manage().window().maximize();
		
		// implicit wait 
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
		// navigate to an application 
		driver.get("https://demo.guru99.com/test/drag_drop.html");
		
		//navigate to an application
		driver.get("https://demo.guru99.com/test/drag_drop.html");
               //Locate source and destination elements
		WebElement drag1 = driver.findElement(By.xpath("//a[text()=' BANK '] "));
		WebElement drop1= driver.findElement(By.id("bank"));
		WebElement drag2 = driver.findElement(By.xpath(" //a[text()=' 5000 ']"));		
		WebElement drop2 = driver.findElement(By.id("amt7"));
		WebElement drag3 = driver.findElement(By.xpath("//a[text()=\" SALES \"]"));
		WebElement drop3 = driver.findElement(By.id("loan"));
		WebElement drag4 = driver.findElement(By.xpath(" //a[text()=' 5000 ']"));	
		WebElement drop4 = driver.findElement(By.id("amt8"));
  	    Thread.sleep(3000);

	//create object for action class
		Actions act = new Actions(driver);	

	//perform drag and drop 
		act.dragAndDrop(drag1,drop1).perform();
		Thread.sleep(3000);
		
		act.dragAndDrop(drag2,drop2).perform();
		Thread.sleep(3000);
		
		act.dragAndDrop(drag3,drop3).perform();
		Thread.sleep(3000);
		
		act.dragAndDrop(drag4,drop4).perform();
  	    Thread.sleep(3000);
  	    
  	   WebElement perfect_ele = driver.findElement(By.id("equal"));
  	   System.out.println(perfect_ele.getText());
  	   Thread.sleep(3000);
  	    //close the browser 
  	    driver.quit();



	}

}
