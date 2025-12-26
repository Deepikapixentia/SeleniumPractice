package radioandcheckboxes;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class CheckBoxespract {
	WebDriver driver;
	WebElement milk;
	WebElement butter;
	WebElement cheese;
	JavascriptExecutor js;
	

	@BeforeMethod
	public void setUP() throws InterruptedException {
		driver = new ChromeDriver();
		driver.get("https://echoecho.com/htmlforms09.htm");
		driver.manage().window().maximize();
		Thread.sleep(2000);

		milk = driver.findElement(By.xpath("//input[@value='Milk']"));
		butter = driver.findElement(By.xpath("//input[@value='Butter']"));
		cheese = driver.findElement(By.xpath("//input[@value='Cheese']"));
		js = (JavascriptExecutor) driver;

	}

	@Test
	public void test() throws InterruptedException {
		Assert.assertTrue(butter.isSelected());
		Assert.assertFalse(milk.isSelected());
		Assert.assertFalse(cheese.isSelected());
	}

	@Test
	public void allunchecktest() {
		List<WebElement> allchecks = driver.findElements(By.xpath("//td[@class='table5']/input[@type='checkbox']"));

		for (WebElement checkbox : allchecks) {

			if (checkbox.isSelected()) {
				js.executeScript("arguments[0].scrollIntoView({block:'center'})", checkbox);
				checkbox.click();
			}
		}

		Assert.assertFalse(milk.isSelected());
		Assert.assertFalse(butter.isSelected());
		Assert.assertFalse(cheese.isSelected());
	}

	@Test
	public void allchecktest() {
		List<WebElement> allcheckboxes = driver.findElements(By.xpath("//td[@class='table5']/input[@type='checkbox']"));

		for (WebElement checkboxes : allcheckboxes) {

			if (!checkboxes.isSelected()) {
				js.executeScript("arguments[0].scrollIntoView({block:'center'})", checkboxes);
				checkboxes.click();
			}
		}

		Assert.assertTrue(milk.isSelected());
		Assert.assertTrue(butter.isSelected());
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
