package miscellaneous_actions;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class RightClick {
	WebDriver driver;
	
	@BeforeMethod
	public void setUP() {
	driver =new ChromeDriver();
	driver.get("https://swisnl.github.io/jQuery-contextMenu/demo.html");
	driver.manage().window().maximize();
	}
	
	
	@Test
	public void mouseHoverTest() {		
				
	Actions action=new Actions(driver);
	action.pause(2000);
	action.contextClick(driver.findElement(By.xpath("//span[text()='right click me']")))
	.keyDown(Keys.DOWN).pause(1000)
	.keyDown(Keys.DOWN).pause(1000)
	.keyDown(Keys.DOWN).pause(1000)
	.keyDown(Keys.ENTER)
	.build().perform();

	}
	
	@AfterMethod
	public void tearDown() throws InterruptedException {
		Thread.sleep(3000);
		driver.quit();
		
	}
}

