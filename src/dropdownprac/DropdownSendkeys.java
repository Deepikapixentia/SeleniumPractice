package dropdownprac;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class DropdownSendkeys {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		
		driver.get("https://www.amazon.in/");	
		System.out.println(driver.getTitle());
		Thread.sleep(3000);
		driver.findElement(By.id("searchDropdownBox")).sendKeys("Watches");
		Thread.sleep(1000);
		driver.findElement(By.id("twotabsearchtextbox")).click();
		driver.findElement(By.id("twotabsearchtextbox")).sendKeys("Titan");
		driver.findElement(By.id("nav-search-submit-button")).click();
		System.out.println(driver.getTitle());
		Thread.sleep(3000);
		
				
		driver.quit();
		

	}

}
