package js_and_takesscreenshot;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class JavaScriptExecutor {

	WebDriver driver;

	@BeforeMethod
	public void setUP() throws InterruptedException {
		driver = new ChromeDriver();
		driver.get("https://www.pepperfry.com/");
		driver.manage().window().maximize();
		Thread.sleep(2000);
	}

	@Test
	public void test() throws InterruptedException {
		
		try{
		driver.findElement(By.xpath("//a[@class='close-modal']")).click();
		}
		catch(NoSuchElementException e) {
		System.out.println("no popup found");
		}
		Thread.sleep(1000);
		WebElement sell=driver.findElement(By.xpath("//div[text()='Sell on Pepperfry']"));
	
		JavascriptExecutor js=(JavascriptExecutor)driver;
	//	js.executeScript("arguments[0].scrollIntoView()", sell);- ElementClickInterceptedException
	//	js.executeScript("arguments[0].scrollIntoView(true)", sell); - ElementClickInterceptedException
	//	js.executeScript("arguments[0].scrollIntoView(false)", sell); - worked
		js.executeScript("arguments[0].scrollIntoView({block:'center'})", sell); // worked
		
		Thread.sleep(2000);
	//	sell.click();
		js.executeScript("arguments[0].click()", sell);
		
	}

	@AfterMethod
	public void tearDown()  {
		try {
			Thread.sleep(3000);
		} catch (InterruptedException e) {
		
			e.printStackTrace();
		}
		driver.quit();
	}

}
