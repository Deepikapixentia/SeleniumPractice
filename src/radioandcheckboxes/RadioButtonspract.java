package radioandcheckboxes;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;


public class RadioButtonspract {
	WebDriver driver;
	WebElement milk;
	WebElement butter;
	WebElement cheese;
	JavascriptExecutor js;

	@BeforeMethod
	public void setUP() throws InterruptedException {
		driver = new ChromeDriver();
		driver.get("https://echoecho.com/htmlforms10.htm");
		driver.manage().window().maximize();
		Thread.sleep(2000);

		milk = driver.findElement(By.xpath("//input[@value='Milk']"));
		butter = driver.findElement(By.xpath("//input[@value='Butter']"));
		cheese = driver.findElement(By.xpath("//input[@value='Cheese']"));
		js=(JavascriptExecutor)driver;
		
	}

	@Test
	public void test() throws InterruptedException {
		Assert.assertTrue(butter.isSelected());
		Assert.assertFalse(milk.isSelected());
		Assert.assertFalse(cheese.isSelected());
	}

	@Test
	public void test2() {
		js.executeScript("arguments[0].scrollIntoView(true)", milk);		
		milk.click();
		Assert.assertTrue(milk.isSelected());
		Assert.assertFalse(butter.isSelected());
		Assert.assertFalse(cheese.isSelected());
	}

	@Test
	public void test3() {
		js.executeScript("arguments[0].scrollIntoView({block:'center'})", cheese);
		cheese.click();
		Assert.assertFalse(milk.isSelected());
		Assert.assertFalse(butter.isSelected());
		Assert.assertTrue(cheese.isSelected());
	}

	@AfterMethod
	public void tearDown() {
		try {
			Thread.sleep(3000);
		} catch (InterruptedException e) {

			e.printStackTrace();
		}
		driver.quit();
	}

}
