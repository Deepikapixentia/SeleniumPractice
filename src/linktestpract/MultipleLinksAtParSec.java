package linktestpract;

import java.util.Iterator;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class MultipleLinksAtParSec {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.amazon.in/");
//		driver.manage().window().maximize();
		Thread.sleep(3000);

		WebElement letus = driver.findElement(By.xpath("//div[text()='Let Us Help You']/parent::div"));
		List<WebElement> letuslinks = letus.findElements(By.tagName("a"));
		System.out.println("no of links present are: " + letuslinks.size());

//		System.out.println("enhanced or for each loop");

		for (WebElement seclinks : letuslinks) {			
			System.out.println(seclinks.getText());
												
		}

		 System.out.println("----------------------------------"); 
		 System.out.println("iterator while loop"); 
		 Iterator<WebElement> it =letuslinks.iterator(); 
		 while (it.hasNext()) {
		 System.out.println(it.next().getText()); }
		 
		driver.quit();

	}

}
