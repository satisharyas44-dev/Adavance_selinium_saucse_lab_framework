package Helper_Attribute;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Reporter;
import org.testng.annotations.Test;

public class Enabled {
	
WebDriver driver;
	
	@Test(groups = "regression")
	public void Amazon()
	{
	driver = new ChromeDriver()	;
	driver.get("https://www.facebook.com/");
	Reporter.log("Amazon execute",true);
	driver.close();
	
	
	

}
}