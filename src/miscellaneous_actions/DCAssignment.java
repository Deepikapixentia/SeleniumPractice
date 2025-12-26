package miscellaneous_actions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class DCAssignment {
	
	WebDriver driver;
	
	@BeforeMethod
	public void setUP() throws InterruptedException {
	driver =new ChromeDriver();
	driver.get("https://selenium-prd.firebaseapp.com/");
	driver.manage().window().maximize();
	driver.findElement(By.id("email_field")).sendKeys("admin123@gmail.com");
	driver.findElement(By.id("password_field")).sendKeys("admin123");
	driver.findElement(By.xpath("//button[text()='Login to Account']")).click();
	Thread.sleep(6000);
	
	}
	
	
	@Test
	public void mouseHoverTest() {						
	Actions action=new Actions(driver);

	action.moveToElement(driver.findElement(By.xpath
			("//a[text()='Drag & Drop']/parent::div[@class='dropdown-content']/preceding-sibling::button")))
	
	.click(driver.findElement(By.xpath("//a[text()='Double Click']"))).build().perform();
	
	action.pause(2000);
	action.moveToElement(driver.findElement(By.xpath
			("//a[text()='Drag & Drop']/parent::div[@class='dropdown-content']/preceding-sibling::button")))
	
	.click(driver.findElement(By.xpath("//a[text()='Double Click']")))
	.build().perform();
	
	action.pause(2000);
	for(int i=0; i<5;i++) {			
	action.doubleClick(driver.findElement(By.xpath("//button[text()='Double Click']"))).build().perform();
	action.pause(2000);
	}

		
	}
	
	@AfterMethod
	public void tearDown() throws InterruptedException {
		Thread.sleep(5000);
		driver.quit();
		
	}


}
