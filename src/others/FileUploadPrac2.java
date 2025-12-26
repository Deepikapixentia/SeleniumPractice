package others;

import java.awt.AWTException;
import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class FileUploadPrac2 {
	WebDriver driver;

	@BeforeMethod
	public void setUP() throws InterruptedException {
		driver = new ChromeDriver();
		driver.get("https://demoqa.com/automation-practice-form");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
	}

	@Test
	public void test() throws InterruptedException, AWTException {
	driver.findElement(By.xpath("//input[@class='form-control-file']"))
	.sendKeys("C:\\\\Users\\\\dlakkamraju\\\\Downloads\\\\badge-2.jpg");
	
	// as it a input field we can use the send keys 
	//but for the label we have use robot class to upload the files
	
	
	

	}

	@AfterMethod
	public void tearDown() throws InterruptedException {
		Thread.sleep(3000);
		driver.quit();
	}

}
