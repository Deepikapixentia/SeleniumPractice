package waitsprac;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class ExplicitWaitusingFluentWait {
	WebDriver driver;
	FluentWait<WebDriver> fwait=new FluentWait<WebDriver>(driver).withTimeout(Duration.ofSeconds(30))
			.pollingEvery(Duration.ofMillis(200)).ignoring(TimeoutException.class);

	@BeforeMethod
	public void setUP() throws InterruptedException {
		driver = new ChromeDriver();
		driver.get("https://bonigarcia.dev/selenium-webdriver-java/slow-calculator.html");
		driver.manage().window().maximize();
		
	}

	@Test
	public void test() throws InterruptedException {
		driver.findElement(By.xpath("//span[text()='3']")).click();
		driver.findElement(By.xpath("//span[text()='+']")).click();
		driver.findElement(By.xpath("//span[text()='2']")).click();
		driver.findElement(By.xpath("//span[text()='=']")).click();		
		fwait.until(ExpectedConditions.invisibilityOf(driver.findElement(By.id("spinner"))));
		String result=driver.findElement(By.xpath("//div[@class='screen']")).getText();
		Assert.assertEquals(result, "5");

	}


	@AfterMethod
	public void tearDown() {
		
		driver.quit();
	}

}
