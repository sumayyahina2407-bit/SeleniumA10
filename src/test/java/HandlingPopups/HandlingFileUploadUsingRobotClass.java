package HandlingPopups;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.Toolkit;
import java.awt.datatransfer.StringSelection;
import java.awt.event.KeyEvent;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class HandlingFileUploadUsingRobotClass {

	public static void main(String[] args) throws InterruptedException, AWTException {
		// launch the browser 
		WebDriver driver = new ChromeDriver();
		
		//maximize the window 
		driver.manage().window().maximize();
		
		// implicit wait 
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
		// navigate to an application 
		driver.get("https://the-internet.herokuapp.com/upload");
		
		// identify the file upload button and click on it 
		WebElement upload = driver.findElement(By.id("file-upload"));
		
		Actions act = new  Actions(driver);
		act.click(upload).perform();
		
		Thread.sleep(3000);
		
		// select the file from local system 
		StringSelection str = new StringSelection("C:\\Users\\redhi\\OneDrive\\Desktop\\SQL.LST");
		
		// copy the file to clipboard 
		Toolkit.getDefaultToolkit().getSystemClipboard().setContents(str, null);
		
		// using robot class pass the file path and click enter 
		Robot r = new Robot();
		r.keyPress(KeyEvent.VK_CONTROL);
		r.keyPress(KeyEvent.VK_V);
		
		r.keyRelease(KeyEvent.VK_CONTROL);
		r.keyRelease(KeyEvent.VK_V);
		
		r.keyPress(KeyEvent.VK_ENTER);
		r.keyRelease(KeyEvent.VK_ENTER);
		
		Thread.sleep(3000);
		
		//close the browser 
		driver.quit();
		

	}

}
