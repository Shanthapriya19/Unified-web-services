package automationtesting;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Flow1standard_user 
{

		public static void main(String[] args)  throws InterruptedException, AWTException, IOException
		   { 
			   WebDriver driver=new ChromeDriver();
			   driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
			   driver.manage().window().maximize();
			   driver.get("https://www.saucedemo.com");
			   
			   driver.findElement(By.id("user-name")).sendKeys("standard_user");
			   driver.findElement(By.id("password")).sendKeys("secret_sauce");
			   driver.findElement(By.id("login-button")).click();
			   Thread.sleep(3000);
			
			   Robot robot = new Robot();
			   robot.keyPress(KeyEvent.VK_ENTER);
			   robot.keyPress(KeyEvent.VK_ENTER);
			   robot.keyRelease(KeyEvent.VK_ENTER);
			   robot.keyRelease(KeyEvent.VK_ENTER);
			   Thread.sleep(1000);

			   driver.findElement(By.id("add-to-cart-sauce-labs-backpack")).click();
		       driver.findElement(By.id("add-to-cart-sauce-labs-bike-light")).click();
			   driver.findElement(By.id("shopping_cart_container")).click();
		       Thread.sleep(1000);
		       
		       JavascriptExecutor js = (JavascriptExecutor) driver;
	           js.executeScript("window.scrollBy(0,500)");
	        
	        
		       driver.findElement(By.id("checkout")).click();
		       Thread.sleep(2000);
		       
		       driver.findElement(By.id("first-name")).sendKeys("Shantha Priya");
		       driver.findElement(By.id("last-name")).sendKeys("T");
		       driver.findElement(By.id("postal-code")).sendKeys("603108");
		       Thread.sleep(1000);
		       
		       driver.findElement(By.id("continue")).click();
		       Thread.sleep(3000);
		      
		       driver.findElement(By.id("finish")).click();
		       Thread.sleep(3000);  
		   }




}
