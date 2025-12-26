package webelementmethods;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class WebElementMethods1 {

	@SuppressWarnings("deprecation")
	public static void main(String[] args) throws InterruptedException {
		
		
	WebDriver driver= new ChromeDriver();
//after typing the webdriver and chromedriver for each just click on ctrl+space errors will be closed
	
		driver.get("https://paptrack-dev.azurewebsites.net/provider/login");
		Thread.sleep(2000);	
		driver.findElement(By.className("css-nbl5tj")).submit();
		driver.findElement(By.name("email")).clear();
		driver.findElement(By.name("email")).sendKeys("lkanumuru@pixentia.com");
		Thread.sleep(1000);
		driver.findElement(By.id("password")).sendKeys("Tes123$");
		Thread.sleep(1000);
		driver.findElement(By.xpath("//*[@id=\"root\"]/div/div/form/button")).click();
		Thread.sleep(1000);
		System.out.println(driver.findElement(By.id("password-helper-text")).getText());
		System.out.println(driver.findElement(By.id("password-helper-text")).getAttribute("class"));
		System.out.println(driver.findElement(By.id("password-helper-text")).getAttribute("name"));
		System.out.println(driver.findElement(By.id("password-helper-text")).getCssValue("color"));
		System.out.println(driver.findElement(By.id("password-helper-text")).getLocation());
//		System.out.println(driver.findElement(By.id("password-helper-text")).getRect());
		System.out.println(driver.findElement(By.id("password-helper-text")).getSize());
		System.out.println(driver.findElement(By.id("password-helper-text")).isDisplayed());
		System.out.println(driver.findElement(By.id("password-helper-text")).getTagName());
		
//		driver.findElement(By.id("password")).clear();
// the email and password texts are not getting cleared using clear method due to the application settings
// so using the keyboards or java script to clear the value		
//	driver.findElement(By.id("password")).sendKeys(Keys.BACK_SPACE); --single letter removed
		
		driver.findElement(By.id("password")).sendKeys(Keys.CONTROL +"a", Keys.DELETE );
		Thread.sleep(1000);
		
		driver.findElement(By.id("password")).sendKeys("Test123$");
		
System.out.println(driver.findElement(By.xpath("//*[@id=\"root\"]/div/div/form/label/span[1]/input")).isEnabled());		
System.out.println(driver.findElement(By.xpath("//*[@id=\"root\"]/div/div/form/label/span[1]/input")).isSelected());
System.out.println(driver.findElement(By.xpath("//*[@id=\"root\"]/div/div/form/label/span[1]/input")).getRect());		
        Thread.sleep(2000);
       driver.findElement(By.xpath("//*[@id=\"root\"]/div/div/form/label/span[1]/input")).click();
		
//	driver.findElement(By.xpath("//*[@id=\"root\"]/div/div/form/button")).click(); 
// instead of clicking on the submit button we can directly submit the form using submit method
       
       
       
		Thread.sleep(3000);
		
		
		driver.quit();
		
		

	}

}
