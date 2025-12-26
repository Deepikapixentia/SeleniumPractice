package others;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class DynamicWebTablesPrac {
	WebDriver driver;

	@BeforeMethod
	public void setUP() throws InterruptedException {
		driver = new ChromeDriver();
		driver.get("https://www.timeanddate.com/worldclock/");
		driver.manage().window().maximize();
		Thread.sleep(2000);
	}

	@Test
	public void test() throws InterruptedException {
		WebElement table = driver.findElement(By.xpath("//table[@class='zebra fw tb-theme']/tbody"));
		List<WebElement> allrows = table.findElements(By.tagName("tr"));

		for (WebElement rows : allrows) {

			List<WebElement> allcolumns = rows.findElements(By.tagName("td"));
			for (WebElement column : allcolumns) {
				System.out.print(column.getText() + "\t");
			}
			System.out.println();
		}

	}

	@AfterMethod
	public void tearDown() throws InterruptedException {
		Thread.sleep(3000);
		driver.quit();
	}

}
