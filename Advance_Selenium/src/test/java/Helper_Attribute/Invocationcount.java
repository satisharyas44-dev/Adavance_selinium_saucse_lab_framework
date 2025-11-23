package Helper_Attribute;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Reporter;
import org.testng.annotations.Test;

public class Invocationcount {

	WebDriver driver;
	
	@Test(invocationCount = 5, groups = "smoke")
	public void Amazon()
	{
	driver = new ChromeDriver()	;
	driver.get("https://www.amazon.com/");
	Reporter.log("Amazon execute",true);
	driver.close();
	
	
	}
	
	
}
 