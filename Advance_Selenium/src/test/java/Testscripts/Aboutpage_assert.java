package Testscripts;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class Aboutpage_assert {

	private static final String String = null;

	@Test
		public void run() throws InterruptedException {
			
			
			WebDriver driver = new ChromeDriver();
			driver.manage().window().maximize();
			driver.get("https://www.saucedemo.com");
			Thread.sleep(1000);
			
			driver.findElement(By.xpath("//input[@id='user-name']")).sendKeys("standard_user");
			driver.findElement(By.xpath("//input[@id='password']")).sendKeys("secret_sauce");
		    driver.findElement(By.xpath("//input[@id='login-button']")).click();
			Thread.sleep(3000);
			driver.findElement(By.id("add-to-cart-sauce-labs-backpack")).click();
			
			
			Thread.sleep(3000);
			driver.findElement(By.id("react-burger-menu-btn")).click();
			Thread.sleep(3000);
			driver.findElement(By.id("about_sidebar_link")).click();
			Thread.sleep(3000);
      
			String expected_test = "Build apps users love with AI-driven quality";
			 WebElement main_title = driver.findElement(By.xpath("//h1[text ()=\"Build apps users love with AI-driven quality\"]"));
			 String   title_text = main_title.getText();
			  System.out.println(title_text);
			  
			 // hard_Assertion
			  //Assert.assertEquals(title_text, expected_test,"incorrect page");
			  
			  
			  //Soft_assertion
			  SoftAssert soft = new SoftAssert();
			  soft.assertEquals(title_text, expected_test,"incorrect page");
			  
			  driver.navigate().back();
			  soft.assertAll();
			  
			  
			
			
		}
}
