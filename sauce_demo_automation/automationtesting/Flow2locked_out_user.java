package automationtesting;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Flow2locked_out_user 
{
	public static void main(String[] args) throws InterruptedException  
	   { 
		   WebDriver driver=new ChromeDriver();
		   driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		   driver.manage().window().maximize();
		   driver.get("https://www.saucedemo.com");
		   
		   driver.findElement(By.id("user-name")).sendKeys("locked_out_user");
		   driver.findElement(By.id("password")).sendKeys("secret_sauce");
		   driver.findElement(By.id("login-button")).click();
		   
		   
		   String actualMsg = driver.findElement(By.xpath("//h3")).getText();

	        String expectedMsg ="Epic sadface: Sorry, this user has been locked out.";

	        if(actualMsg.equals(expectedMsg))
	        {
	            System.out.println("Test Passed");
	            System.out.println(actualMsg);
	        }
	        else
	        {
	            System.out.println("Test Failed");
	        }
		   Thread.sleep(3000);
	   }

}
