package HandlingAutoSuggestion;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FetchALLTheSugg {

	public static void main(String[] args) throws InterruptedException {
		
		// launch the browser 
		
		WebDriver driver = new ChromeDriver();
		
		// maximize the window 
		
		driver.manage().window().maximize();
		
		// implicite wait 
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
		// navigate to application 
		driver.get("https://www.google.com/");
		
		// identify the search tf and pass the text 
		
		driver.findElement(By.name("q")).sendKeys("sel");
		
		// listing out all the suggestion 
		
		List<WebElement> sugg = driver.findElements(By.xpath("//span[contains(text(),'sel')]"));
		
		for(WebElement ele: sugg ) {
			
			System.out.println("All the suggestion :" + ele.getText());
		}
          
		Thread.sleep(3000);
		// close the browser 
		
		driver.quit();
	}

}
