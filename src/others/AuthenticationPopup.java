package others;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.Toolkit;
import java.awt.datatransfer.StringSelection;
import java.awt.event.KeyEvent;
import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class AuthenticationPopup {
	WebDriver driver;

	@BeforeMethod
	public void setUP() throws InterruptedException {
		driver = new ChromeDriver();
		driver.get("https://practice.expandtesting.com/basic-auth");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
	}

	@Test
	public void test() throws InterruptedException, AWTException {
	
	
	String text="admin";
	
	// Copy the file path to the clip board
	StringSelection stringselection =new StringSelection(text);
	
	Toolkit.getDefaultToolkit().getSystemClipboard().setContents(stringselection, null); 
	
	// paste the file path from the clip board to text field
	Robot r=new Robot();
	
	// user name
	r.keyPress(KeyEvent.VK_CONTROL);
	r.keyPress(KeyEvent.VK_V);
	r.keyRelease(KeyEvent.VK_V);
	r.keyRelease(KeyEvent.VK_CONTROL);
	// click on tab to move to the password field
	r.keyPress(KeyEvent.VK_TAB);
	r.keyRelease(KeyEvent.VK_TAB);
	// password
	r.keyPress(KeyEvent.VK_CONTROL);
	r.keyPress(KeyEvent.VK_V);
	r.keyRelease(KeyEvent.VK_V);
	r.keyRelease(KeyEvent.VK_CONTROL);
	// enter
	Thread.sleep(2000);
	r.keyPress(KeyEvent.VK_ENTER);
	r.keyRelease(KeyEvent.VK_ENTER);
	
	Assert.assertEquals(driver.findElement(By.xpath("//p[@class='alert alert-success']/b")).getText(),
			"Congratulations! You must have the proper credentials.");
	

	}

	@AfterMethod
	public void tearDown() throws InterruptedException {
		Thread.sleep(3000);
		driver.quit();
	}

}
