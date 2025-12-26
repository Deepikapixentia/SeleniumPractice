package others;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.SearchContext;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class ShadowRootPrac {
	WebDriver driver;

	@BeforeMethod
	public void setUP() throws InterruptedException {
		driver = new ChromeDriver();
		driver.get("https://www.salesforce.com/in/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		
	}

	@Test
	public void test() throws InterruptedException {
		
	WebElement parent1=driver.findElement(By.xpath("//hgf-c360nav[@data-lwr-props-id='lwcprops483b']"));
	SearchContext shadow1=parent1.getShadowRoot();
	WebElement parent2=shadow1.findElement(By.cssSelector("hgf-c360login[aria-haspopup='true']"));
	SearchContext shadow2 =parent2.getShadowRoot();
	WebElement loginbutton=shadow2.findElement(By.cssSelector("hgf-button[slot='source'][aria-controls='login-unauth-content']"));
	
	loginbutton.click();
	
	shadow2.findElement(By.cssSelector("a[data-tracking-stable='salesforceLogin']")).click();
	
	
		
	}

	@AfterMethod
	public void tearDown() throws InterruptedException {
		Thread.sleep(3000);
		driver.quit();
	}

}
