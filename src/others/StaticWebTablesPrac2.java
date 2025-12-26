package others;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class StaticWebTablesPrac2 {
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

// rows full x path
		// html/body/div[5]/section[1]/div/section/div[1]/div/table/tbody/tr[1]/td[1]
		// table/tbody/tr[1]/td[1]

// columns in row x path
		// html/body/div[5]/section[1]/div/section/div[1]/div/table/tbody/tr[1]/td[8]
		// table/tbody/tr[1]/td[8]

		// to get all data

		String part1 = ("//table/tbody/tr[");
		String part2 = ("]/td[");
		String part3 = ("]");

		for (int i = 1; i <= 36; i++) {
		for (int j = 1; j <= 8; j++) {
		System.out.print(driver.findElement(By.xpath(part1+i+part2+j+part3)).getText()+"\t");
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
