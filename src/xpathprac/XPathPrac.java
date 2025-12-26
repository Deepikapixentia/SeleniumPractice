package xpathprac;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class XPathPrac {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver=new ChromeDriver();
		driver.get("https://paptrack-dev.azurewebsites.net/provider/user");
		Thread.sleep(3000);
			
		// tag name and attribute
		driver.findElement(By.xpath("//input[@name='email']")).sendKeys("lkanumuru@pixentia.com");
		Thread.sleep(3000);
		
		// tag name and contains
		driver.findElement(By.xpath("//input[contains(@class,'MuiInputBase-input') "
				+ "and @autocomplete='current-password']\r\n")).sendKeys("Test123$");
		Thread.sleep(3000);
		
	//	contains and child
		
		// check box
		driver.findElement(By.xpath("//span[contains(@class,'MuiCheckbox-root')]"
				+ "/child::input[contains(@class,'PrivateSwitchBase-input')]")).click();		
		
		// check box
driver.findElement(By.xpath("//label[.//span[text()='Remember Me']]//input[@type='checkbox']\r\n")).click();
		Thread.sleep(3000);
		
		
		driver.findElement(By.xpath("//button[@type='submit']")).click();

	}

}
