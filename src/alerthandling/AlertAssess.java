package alerthandling;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class AlertAssess {

	WebDriver driver;

	@BeforeMethod
	public void setUP() throws InterruptedException {
		driver = new ChromeDriver();
		driver.get("https://demo.guru99.com/V4/");
		driver.manage().window().maximize();
		Thread.sleep(2000);
	}

	@Test
	public void test() throws InterruptedException {
		driver.findElement(By.xpath("//input[@name='uid']")).sendKeys("mngr47659");
		Thread.sleep(1000);
		driver.findElement(By.xpath("//input[@name='password']")).sendKeys("Toan123@");
		Thread.sleep(1000);
		driver.findElement(By.xpath("//input[@name='btnLogin']")).click();
		Thread.sleep(2000);
		driver.findElement(By.linkText("Delete Customer")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//input[@name='cusid']")).sendKeys("7411258");
		driver.findElement(By.xpath("//input[@name='AccSubmit']")).click();
		// alert handling
		Alert al = driver.switchTo().alert();
		Assert.assertEquals(al.getText(), "Do you really want to delete this Customer?");
		Thread.sleep(2000);
		al.accept();

		// second alert
		Thread.sleep(1000);
		Assert.assertEquals(al.getText(), "Customer does not exist!!");
		Thread.sleep(2000);
		al.accept();

	}

	@AfterMethod
	public void tearDown() throws InterruptedException {
		Thread.sleep(3000);
		driver.quit();
	}

}
