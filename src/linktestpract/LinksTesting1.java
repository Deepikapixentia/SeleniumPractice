package linktestpract;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class LinksTesting1 {
	public static void main(String[] args) throws InterruptedException {
			
	WebDriver driver=new ChromeDriver();	
	driver.get("https://chasma-novo-dev.azurewebsites.net/");
	driver.manage().window().maximize();
	Thread.sleep(2000);
	System.out.println(driver.getTitle());
	System.out.println(driver.getCurrentUrl());
	Thread.sleep(2000);
	
	//forgot password link	
	driver.findElement(By.linkText("Forgot password?")).click();
	Thread.sleep(2000);
	System.out.println(driver.getTitle());
	System.out.println(driver.getCurrentUrl());
	
	// coming back to login page using partial link text
	driver.findElement(By.partialLinkText("Click ")).click();
	Thread.sleep(2000);
	System.out.println(driver.getTitle());
	System.out.println(driver.getCurrentUrl());
	Thread.sleep(2000);
	driver.quit();

}

}
