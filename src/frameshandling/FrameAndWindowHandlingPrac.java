package frameshandling;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class FrameAndWindowHandlingPrac {

	WebDriver driver;

	@BeforeMethod
	public void setUP() throws InterruptedException {
		driver = new ChromeDriver();
		driver.get("https://demo.guru99.com/test/guru99home/");
		driver.manage().window().maximize();
		Thread.sleep(3000);
	}

	@Test
	public void windowHandles() throws InterruptedException {

		String parentwindow = driver.getWindowHandle();
		System.out.println(parentwindow);
		System.out.println("parent window title is "+ driver.getTitle());
		driver.switchTo().frame(driver.findElement(By.xpath("//iframe[@id='a077aa5e']")));

		driver.findElement(By.xpath("//a[@href='http://www.guru99.com/live-selenium-project.html']")).click();
		Thread.sleep(3000);

		Set<String> allwindows = driver.getWindowHandles();
		for (String newwind : allwindows) {
			if (!newwind.equals(parentwindow)) {
				driver.switchTo().window(newwind);
				break;
			}
		}
		
		System.out.println("new window title is "+driver.getTitle());
		driver.findElements(By.xpath("//div[contains(@class,'kt-row-column-wrap kt-has-4-columns')]"));

	}

	@AfterMethod
	public void tearDown() throws InterruptedException {

		Thread.sleep(3000);
		driver.quit();
	}

}
