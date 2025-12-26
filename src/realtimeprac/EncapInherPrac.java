package realtimeprac;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class EncapInherPrac {

	    private void performLogin() throws InterruptedException {
	     WebDriver driver= new ChromeDriver();
	        
	        driver.get("https://paptrack-dev.azurewebsites.net/provider/login");
	        Thread.sleep(3000);

	        // Login actions
	        driver.findElement(By.name("email")).sendKeys("lkanumuru@pixentia.com");
	        driver.findElement(By.id("password")).sendKeys("Test123$");
	        driver.findElement(By.xpath("//button[@type='submit']")).click();
	        Thread.sleep(5000);

	        //  validate login 
	        System.out.println("Page title after login: " + driver.getTitle());
	        System.out.println("Page URL after login: " + driver.getCurrentUrl());

	        driver.quit();  
	    }

 //  Public method to encapsulate the internal login process
	    public void login() throws InterruptedException {
	        performLogin();  //Encapsulated call to private method
	    }
	}



