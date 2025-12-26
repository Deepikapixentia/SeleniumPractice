package dropdownprac;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class DropDownSelect3 {

		public static void main(String[] args) throws InterruptedException {
			WebDriver driver=new ChromeDriver();
			driver.get("https://www.amazon.in/");	
			System.out.println(driver.getTitle());
			Thread.sleep(3000);
		
			// using the visible text	
new Select(driver.findElement(By.id("searchDropdownBox"))).selectByVisibleText("Garden & Outdoors");
	
// using ContainsVisibleText -- getting error "java.lang.UnsupportedOperationException"
//			But that method does not exist in Selenium’s Select class. That’s why you're getting this error:
//new Select(driver.findElement(By.id("searchDropdownBox"))).selectByContainsVisibleText("Garden ");
       Thread.sleep(3000);
       driver.quit();
		
		}

	}


