package SelectClass;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class UsingMultiSelectDropDown {

	public static void main(String[] args) throws InterruptedException {
		
		//launch the browser 
		WebDriver driver = new ChromeDriver();
		
	   // maximize the window 
		driver.manage().window().maximize();
		
		// implicite wait 
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
		// navigate to an application 
		driver.get("https://demoapps.qspiders.com/ui/dropdown/multiSelect?sublist=1");
		
		
		// identify the dd 
		
	WebElement dd = driver.findElement(By.id("select-multiple-native"));
	
	// create an obj of select 
	   Select s = new Select(dd);
	   
	   // select the option using index, value and visible text 
	   s.selectByIndex(2);
	   Thread.sleep(2000);
	   
	   s.selectByValue("Solid Gold Petite Micropave ");
	   Thread.sleep(2000);
	   s.selectByVisibleText("Rain Jacket Women Wi...");
	   Thread.sleep(2000);
	   // fetch all the option 
	   
	  List<WebElement> option = s.getOptions();
	  
	  for(WebElement ele: option) {
		  
		  System.out.println("All the option :" + ele.getText());
		  
	  }
	  
	  // fetch all the selected option 
	 List<WebElement> selected = s.getAllSelectedOptions();
	 
	 for(WebElement ele: selected) {
		 
		 System.out.println(" Selected option " + ele.getText());
	 }
	 
	 // fetch the first select option 
	 
	 System.out.println(" first select option " + s.getFirstSelectedOption().getText());
	 
	 // deselect option 
	 
	 s.deselectByIndex(2);
	 Thread.sleep(2000);
	 s.deselectByValue("Solid Gold Petite Micropave ");
	 Thread.sleep(2000);
	 s.deselectByVisibleText("Rain Jacket Women Wi...");
	 Thread.sleep(2000);
	 
	 // check whether dd is multi select dd
	System.out.println("multi select dd : " +  s.isMultiple());
	
	// close the browser 
	
	driver.quit();

	}

}
