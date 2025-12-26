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
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class FileUploadPrac {
	WebDriver driver;

	@BeforeMethod
	public void setUP() throws InterruptedException {
		driver = new ChromeDriver();
		driver.get("https://www.file.io/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
	}

	@Test
	public void test() throws InterruptedException, AWTException {
	driver.findElement(By.xpath("//label[@class='css-zpjtsm e12cce780']")).click();
	
	String path="C:\\Users\\dlakkamraju\\Downloads\\badge-2.jpg";
	
	// Copy the file path to the clip board
	StringSelection stringselection =new StringSelection(path);
	
	Toolkit.getDefaultToolkit(). //Locates the specific Java AWT bridge for your window system
	getSystemClipboard() // Asks the Toolkit to access the system's shared clip board(memory)
	.setContents(stringselection, null); //the actual copy operation. 
	
	// paste the file path from the clip board to text field
	Robot r=new Robot();
	r.keyPress(KeyEvent.VK_CONTROL);
	r.keyPress(KeyEvent.VK_V);
	r.keyRelease(KeyEvent.VK_V);
	r.keyRelease(KeyEvent.VK_CONTROL);
	
	Thread.sleep(2000);
	r.keyPress(KeyEvent.VK_ENTER);
	r.keyRelease(KeyEvent.VK_ENTER);
	

	}

	@AfterMethod
	public void tearDown() throws InterruptedException {
		Thread.sleep(3000);
		driver.quit();
	}

}
