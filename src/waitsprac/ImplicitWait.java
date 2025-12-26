package waitsprac;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class ImplicitWait {
	WebDriver driver;

	@BeforeMethod
	public void setUP() throws InterruptedException {
		driver = new ChromeDriver();
		driver.get("https://www.pepperfry.com/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	}

	@Test
	public void test() throws InterruptedException {

		try {
			driver.findElement(By.xpath("//a[@class='close-modal']")).click();
		} catch (NoSuchElementException e) {
			System.out.println("no popup found");
		}
	
		WebElement sell = driver.findElement(By.xpath("//div[text()='Sell on Pepperfry']"));
		sell.click();
		
	

	}



	@AfterMethod
	public void tearDown() {
		
		driver.quit();
	}

}
