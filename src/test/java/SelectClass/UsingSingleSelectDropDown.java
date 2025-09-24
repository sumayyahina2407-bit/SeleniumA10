package SelectClass;


	import java.time.Duration;
	import java.util.List;

	import org.openqa.selenium.By;
	import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.WebElement;
	import org.openqa.selenium.chrome.ChromeDriver;
	import org.openqa.selenium.edge.EdgeDriver;
	import org.openqa.selenium.support.ui.Select;

	public class UsingSingleSelectDropDown {


		public static void main(String[] args) throws InterruptedException {

			 //Launch the browser
			WebDriver driver=new ChromeDriver();
			
			//Maximize the window
			driver.manage().window().maximize();
			
			//implicit wait Statement
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
			
			//navigate to an application
			driver.get("https://www.amazon.in/");
			
			//Identify dropdown
			WebElement dd = driver.findElement(By.id("searchDropdownBox"));
			
			//create an obj of select class
			Select s = new Select(dd);
			
			//select the option with index
			s.selectByIndex(14);
			
			Thread.sleep(3000);
			
			//select the option with value
			s.selectByValue("search-alias=dvd");
			
			Thread.sleep(3000);
			
			//select the option by using visible text
			s.selectByVisibleText("Video Games");
			
			Thread.sleep(3000);
			
			//Fetch all the options
			List<WebElement> options = s.getOptions();
			for(WebElement ele:options)
			{
				System.out.println("Options:"+ele.getText());
			}
			
			
			//fetch all the selected options
			List<WebElement> selectedoptions = s.getAllSelectedOptions();
			for(WebElement ele1:selectedoptions)
			{
				System.out.println("Selected Options:"+ele1.getText());
			}
			
			
			//fetch the first selected option
			System.out.println("first selected option:"+s.getFirstSelectedOption().getText());
			
			//check whether the DD is  multi select DD
			System.out.println("Multi select DD:"+s.isMultiple());
			
			//Close the browser
			driver.quit();
			
			
			

		}

	}
