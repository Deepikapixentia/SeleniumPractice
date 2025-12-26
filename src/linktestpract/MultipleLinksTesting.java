package linktestpract;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class MultipleLinksTesting {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.get("https://chasma-novo-dev.azurewebsites.net/");
		driver.manage().window().maximize();
		Thread.sleep(3000);

		List<WebElement> alllinks = driver.findElements(By.tagName("a"));
		System.out.println("no of links present are: " + alllinks.size());

		for (int i = 0; i < alllinks.size(); i++) {
			alllinks = driver.findElements(By.tagName("a"));// again given to again find the elements in loop
			System.out.println(alllinks.get(i).getText());
//	to click on the links and check them
			alllinks.get(i).click();
			Thread.sleep(4000);
			System.out.println("current page URL is : " + driver.getCurrentUrl());
			driver.navigate().back();

			Thread.sleep(4000);
		}
		driver.quit();

	}

}
