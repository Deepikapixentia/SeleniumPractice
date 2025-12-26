package dropdownprac;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class DropDownSelect2 {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.amazon.in/");	
		System.out.println(driver.getTitle());
		Thread.sleep(3000);
	
		// using the value = attribute value	
new Select(driver.findElement(By.id("searchDropdownBox"))).selectByValue("search-alias=computers");
	
	driver.quit();
	}

}
