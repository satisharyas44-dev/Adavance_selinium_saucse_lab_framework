package Testscripts;

import java.io.File;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import org.testng.Assert;
import org.testng.annotations.Test;

public class facebooklogin {
	
	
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
		driver.findElement(By.xpath("//a[@class=\"shopping_cart_link\"]")).click();
		Thread.sleep(3000);
		driver.findElement(By.id("checkout")).click();
		Thread.sleep(3000);


		driver.findElement(By.id("first-name")).sendKeys("user");

		driver.findElement(By.id("last-name")).sendKeys("standard");

		driver.findElement(By.id("postal-code")).sendKeys("842002");
		Thread.sleep(3000);

		driver.findElement(By.id("continue")).click();
		
		
		Thread.sleep(3000);

		driver.findElement(By.id("finish")).click();
		

		String expected_test = "Thank you for your order!";
		 WebElement main_title = driver.findElement(By.xpath("//h2[text() =\"Thank you for your order!\"]"));
		 String   title_text = main_title.getText();
		  System.out.println(title_text);
		  
		 // hard_Assertion
		  Assert.assertEquals(title_text, expected_test,"incorrect order");
		

		
	}
		
		
		

	




				
	}

			
		
	
	
	
	



