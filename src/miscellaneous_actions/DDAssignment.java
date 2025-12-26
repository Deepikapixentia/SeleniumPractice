package miscellaneous_actions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class DDAssignment {
	
	WebDriver driver;
	
	@BeforeMethod
	public void setUP() {
	driver =new ChromeDriver();
	driver.get("https://emicalculator.net/");
	driver.manage().window().maximize();
	}
	
	
	@Test
	public void mouseHoverTest() {		
				
	Actions action=new Actions(driver);
	action.pause(2000);
	//loan amount
	action.dragAndDropBy(driver.findElement(By.xpath
	("//div[@id='loanamountslider']/span[contains(@class,'ui-slider-handle')]")),80, 0).perform();
	//interest
	action.pause(2000);
	action.dragAndDropBy(driver.findElement(By.xpath
			("//div[@id='loaninterestslider']/span[contains(@class,'ui-slider-handle')]")),150, 0).perform();
	//tenure
	action.pause(2000);
	action.dragAndDropBy(driver.findElement(By.xpath
			("//div[@id='loantermslider']/span[contains(@class,'ui-slider-handle')]")), -105, 0).perform();
			
	}
	
	@AfterMethod
	public void tearDown() throws InterruptedException {
		Thread.sleep(5000);
		driver.quit();
		
	}


}
