package dropdownprac;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class DropDownSelect {
	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.amazon.in/");	
		System.out.println(driver.getTitle());
		Thread.sleep(3000);

		// using the index value
		
		WebElement dropd=driver.findElement(By.id("searchDropdownBox"));
		// web element is the return type of the find elements
		
//		Select s=new Select();	
// The constructor Select() is undefined add arguments to match the select (webelement)
		Select s=new Select(dropd);
		s.selectByIndex(15); //Collectibles
		
//		new Select(driver.findElement(By.id("searchDropdownBox"))).selectByIndex(15);	
		
		driver.quit();
	}

}
