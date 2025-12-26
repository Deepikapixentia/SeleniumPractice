package others;

import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.time.Duration;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class brokenlinkspract {
	WebDriver driver;

	@BeforeMethod
	public void setUP() throws InterruptedException {
		driver = new ChromeDriver();
		driver.get("https://adactinhotelapp.com/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
	}

	@SuppressWarnings("deprecation")
	@Test
	public void brokenLinks() throws InterruptedException, IOException  {
		
		List <WebElement>  alllinks=driver.findElements(By.tagName("a"));
		
		for(WebElement links:alllinks) {
			String path=links.getAttribute("href");
			
			URL url=new URL(path);		
			HttpURLConnection HttpURLConnection=(HttpURLConnection)url.openConnection();
			HttpURLConnection.connect();
			int responsecode=HttpURLConnection.getResponseCode();
			if(responsecode<400) {
				System.out.println("Link " +links.getText()+ " is valid and response code is "+responsecode);
			}
			else {
				System.out.println("Link " +links.getText()+ " is not valid and response code is "+responsecode);
			}						
		}
	}

	@AfterMethod
	public void tearDown() throws InterruptedException {
		Thread.sleep(3000);
		driver.quit();
	}

}
