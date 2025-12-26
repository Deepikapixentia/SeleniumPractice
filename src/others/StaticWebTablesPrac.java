package others;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class StaticWebTablesPrac {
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
		/// html/body/div[5]/section[1]/div/section/div[1]/div/table/tbody/tr[1]/td[1]
		// table/tbody/tr[1]/td[1]

//html/body/div[5]/section[1]/div/section/div[1]/div/table/tbody/tr[36]/td[1]	
		// table/tbody/tr[36]/td[1]

		// to get all the 1st columns data in all the rows

		String part1 = ("//table/tbody/tr[");
		String part2 = ("]/td[1]");

		for (int i = 1; i <= 36; i++) {
			System.out.println(driver.findElement(By.xpath(part1 + i + part2)).getText());

		}

	}

	@AfterMethod
	public void tearDown() throws InterruptedException {
		Thread.sleep(3000);
		driver.quit();
	}

}
