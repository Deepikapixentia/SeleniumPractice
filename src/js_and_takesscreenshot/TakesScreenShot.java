package js_and_takesscreenshot;

import java.io.File;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class TakesScreenShot {

	WebDriver driver;

	@BeforeMethod
	public void setUP() throws InterruptedException {
		driver = new ChromeDriver();
		driver.get("https://www.irctc.co.in/nget/train-search");
		driver.manage().window().maximize();
		Thread.sleep(3000);
		// driver.switchTo().alert().accept();
		try {
			driver.findElement(By.xpath("//button[contains(@aria-label,'only Aadhaar authenticated')]")).click();
		} catch (NoSuchElementException e) {
			System.out.println("no pop up found");
		}
	}

	@Test
	public void socialMediaLinks() throws InterruptedException, IOException {
		WebElement linkssec = driver.findElement(By.xpath("//div[@class='text-center hidden-xs footer-icons']"));
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("arguments[0].scrollIntoView(true);", linkssec);
		Thread.sleep(2000);

		List<WebElement> socialMediaLinks = driver
				.findElements(By.xpath("//span[@style='margin-left: 50px;']/child::a[@rel='noopener noreferrer']"));

		System.out.println("Number of social media links found: " + socialMediaLinks.size());
		int screenshotCounter = 1;
		String parentwindow = driver.getWindowHandle();
		// for Loop through each link to click on them
		for (int i = 0; i < socialMediaLinks.size(); i++) {
			js.executeScript("arguments[0].click();", socialMediaLinks.get(i));

			Thread.sleep(2000);

			// Capture handles AFTER the click
			Set<String> allwindows = driver.getWindowHandles();
			Iterator<String> it = allwindows.iterator();

			while (it.hasNext()) {	
				String currentHandle = it.next();
				if(!currentHandle.equals(parentwindow)) {
					driver.switchTo().window(currentHandle);
				System.out.println("the current window title is " + driver.getTitle());
				Thread.sleep(1000);
				// Screenshot Logic
				TakesScreenshot ts = (TakesScreenshot) driver;
				File srfile = ts.getScreenshotAs(OutputType.FILE);

				// Use unique filename logic
				String filename = String.format("ss_%d.png", screenshotCounter++);
				FileUtils.copyFile(srfile, new File(System.getProperty("user.dir") + "//" + filename));
				System.out.println("Screenshot saved as: " + filename);
				Thread.sleep(1000);

				driver.close();
				
			}

			// 5. Switch back to the parent window to continue the loop
			driver.switchTo().window(parentwindow);
			Thread.sleep(1000);
			}
		}
	}

	@AfterMethod
	public void tearDown() throws InterruptedException {

		Thread.sleep(3000);
		driver.quit();
	}

}
