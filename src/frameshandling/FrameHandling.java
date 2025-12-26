package frameshandling;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class FrameHandling {
	
	WebDriver driver;
	
	@BeforeMethod
	public void setUP() throws InterruptedException {
		driver =new ChromeDriver();
		driver.get("https://www.angelfire.com/super/badwebs/");
		driver.manage().window().maximize();			
		Thread.sleep(3000);
				
	}
	
	@Test
	public void framehandlingTest() throws InterruptedException {
		String parentwind=driver.getWindowHandle();
		
		//switch using index
	//	driver.switchTo().frame(3);org.openqa.selenium.NoSuchFrameException
		// switch using string
	//	driver.switchTo().frame("main");
		//switch using web element
		driver.switchTo().frame(driver.findElement(By.xpath("//frame[@src='main.htm']")));
		//to click on the here hyperlink which is in frame
		driver.findElement(By.xpath("//a[@href='monkeyspaw.htm']")).click();
		Thread.sleep(2000);
		// to come back to default page
		driver.switchTo().defaultContent();
		//to switch to LHS frame
		driver.switchTo().frame(driver.findElement(By.xpath("//frame[@name='contents']")));
		// click on the i hate frame link in LHS frame
		driver.findElement(By.xpath("//a[@href='http://members.tripod.com/%7EdaGecko/hatefrm.html']")).click();	
		Thread.sleep(2000);
		driver.switchTo().defaultContent();
		//window handle
         Set <String> allwinds=driver.getWindowHandles();
		for(String newwind:allwinds) {
			if(!newwind.equals(parentwind)) {
				driver.switchTo().window(newwind);				
			}					
		}
		driver.switchTo().window(parentwind);
		
	}
	
	@AfterMethod
	public void teardown() throws InterruptedException {
		Thread.sleep(3000);
		driver.quit();
	}
	
	

}
