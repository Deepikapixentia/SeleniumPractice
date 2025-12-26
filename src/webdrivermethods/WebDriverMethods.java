package webdrivermethods;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class WebDriverMethods {
	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver=new ChromeDriver();
		Thread.sleep(2000);
		driver.get("https://equinedev.azurewebsites.net/");	
		Thread.sleep(2000);
		driver.manage().window().maximize();
		Thread.sleep(2000);
		System.out.println("page title is  " + driver.getTitle());
		Thread.sleep(2000);
		System.out.println("site URL is  " +driver.getCurrentUrl());		
		Thread.sleep(2000);
	//	System.out.println(driver.getPageSource()); - to long so the above data is not displaying
		Thread.sleep(2000);
		System.out.println("window handle id is  "+ driver.getWindowHandle());
		Thread.sleep(2000);		
		System.out.println(driver.getWindowHandles());
		driver.close();
		
		driver.quit();
		
		
		
		
	}

}
