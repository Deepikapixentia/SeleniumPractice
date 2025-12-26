package windowhandles;

import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class WindowHandlesPracList {

	WebDriver driver;

	@BeforeMethod
	public void setUP() throws InterruptedException {
		driver = new ChromeDriver();
		driver.get("https://www.irctc.co.in/nget/train-search");
		driver.manage().window().maximize();
		Thread.sleep(3000);
		// driver.switchTo().alert().accept();
		driver.findElement(By.xpath("//button[contains(@aria-label,'only Aadhaar authenticated')]")).click();
	}

	@Test
	   public void socialMediaLinks() throws InterruptedException {
	    List<WebElement> socialMediaLinks = driver.findElements(By.xpath("//span[@style='margin-left: 50px;']/child::a[@rel='noopener noreferrer']"));

        System.out.println("Number of social media links found: " + socialMediaLinks.size());
        
        // enhanced for Loop through each link to click on them
        
        for (WebElement link : socialMediaLinks) {
            // Scroll to the links 
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", link);              
            link.click();
            Thread.sleep(2000);  
        }
        
	
	   //to window handle
            String parentwindow= driver.getWindowHandle();
            Set<String> alllinks= driver.getWindowHandles();
         
            for(String windows:alllinks) {
            if(!alllinks.equals(parentwindow)) {
            	driver.switchTo().window(windows);
            	try {
					Thread.sleep(5000);
				} catch (InterruptedException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				} 
            	System.out.println("the current window title is "+driver.getTitle());
            }     	
            driver.switchTo().window(parentwindow);
            //	driver.switchTo().window(alllinks);
  //The method window(String) in the type WebDriver.TargetLocator is not applicable for the arguments (Set<String>)
            }
           
           }
	
	

	@AfterMethod
	public void tearDown() throws InterruptedException {

		Thread.sleep(3000);
		driver.quit();
	}

}
