package miscellaneous_actions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class MouseHover {
	
	WebDriver driver;
	
	@BeforeMethod
	public void setUP() {
	driver =new ChromeDriver();
	driver.get("https://www.kvb.co.in/");
	driver.manage().window().maximize();
	}
	
	
	@Test
	public void mouseHoverTest() {
	Actions action=new Actions(driver);
	action.moveToElement(driver.findElement(By.xpath("//a[@href='/personal']")))
	.pause(2000).moveToElement(driver.findElement(By.xpath("//a[@href='#p-loans']")))
	.pause(2000).click(driver.findElement(By.xpath("//a[text()='Two Wheeler Loan']")))
	.build().perform();
		
	}
	
	@AfterMethod
	public void tearDown() throws InterruptedException {
		Thread.sleep(2000);
		driver.quit();
		
	}
	

}
