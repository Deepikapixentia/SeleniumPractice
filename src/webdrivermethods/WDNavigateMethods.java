package webdrivermethods;

import java.net.MalformedURLException;
import java.net.URL;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class WDNavigateMethods {

	public static void main(String[] args) throws InterruptedException, MalformedURLException {
		
		
		WebDriver driver=new ChromeDriver();
		
		driver.get("https://chasma-novo-dev.azurewebsites.net/");
		driver.manage().window().maximize();
		Thread.sleep(2000);
		System.out.println(driver.getTitle());
		System.out.println(driver.getCurrentUrl());
		Thread.sleep(2000);
	// clicking on the forget password
		
		driver.findElement(By.className("forgot-password")).click();
		Thread.sleep(2000);
		System.out.println(driver.getTitle());
		System.out.println(driver.getCurrentUrl());
	// going back to login page
		
		driver.navigate().back();
		Thread.sleep(2000);
		System.out.println(driver.getTitle());
		System.out.println(driver.getCurrentUrl());
		
	//	going forward to forgot page
		driver.navigate().forward();
		Thread.sleep(2000);
		System.out.println(driver.getTitle());
		System.out.println(driver.getCurrentUrl());
		
		// calling another application from the forgot page using to method
		
		// to(URL method
		
		URL url=new URL("https://www.facebook.com/");
		driver.navigate().to(url);
		
		//to(string) method
		
//		driver.navigate().to("https://www.facebook.com/");
		Thread.sleep(2000);
		System.out.println(driver.getTitle());
		System.out.println(driver.getCurrentUrl());
		
		driver.quit();
		

	}

}
