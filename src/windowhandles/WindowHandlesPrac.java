package windowhandles;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class WindowHandlesPrac {
	
	
	WebDriver driver;
	
	@BeforeMethod
	public void setUP() throws InterruptedException {
	driver =new ChromeDriver();
	driver.get("https://www.irctc.com/");
	driver.manage().window().maximize();
	Thread.sleep(3000);
	}
	
	@Test
	public void windowHandles() throws InterruptedException {
		
		String parentwindow=driver.getWindowHandle();
		System.out.println(parentwindow);
	driver.findElement(By.xpath("//a[contains(@href,'linkedin.com/company/irctcofficial')]")).click();
	Thread.sleep(3000);
	
	Set<String> allwindows=driver.getWindowHandles();
	for(String child1: allwindows) {
		if(!child1.equals(parentwindow)) {
	      driver.switchTo().window(child1);
	      break;
		}
	}
	
	Thread.sleep(5000);
	System.out.println(driver.getTitle());
	String linkedintab=driver.getWindowHandle();
	driver.findElement(By.xpath("//a[contains(@href,'www.linkedin.com/redir/redirect?')]")).click();
	
	Thread.sleep(6000);
	
	allwindows=driver.getWindowHandles();
	for(String child2: allwindows) {
		if(!child2.equals(parentwindow) && !child2.equals(linkedintab)) {
	      driver.switchTo().window(child2);
	      break;
		}
	}
	
	System.out.println(driver.getTitle());
	driver.switchTo().window(parentwindow);
	System.out.println(driver.getTitle());	
	}
	
	@AfterMethod
	public void tearDown() throws InterruptedException {
		
		Thread.sleep(3000);
		driver.quit();
	}

}
