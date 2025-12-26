package windowhandles;

	import java.time.Duration;
	import java.util.Set;
	import org.openqa.selenium.By;
	import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.chrome.ChromeDriver;
	import org.openqa.selenium.support.ui.ExpectedConditions;
	import org.openqa.selenium.support.ui.WebDriverWait;
	import org.testng.annotations.AfterMethod;
	import org.testng.annotations.BeforeMethod;
	import org.testng.annotations.Test;

	public class  WindowHandlesHelper {

	    WebDriver driver;
	    WebDriverWait wait;

	    @BeforeMethod
	    public void setUp() {
	        driver = new ChromeDriver();
	        driver.manage().window().maximize();
	       wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	        driver.get("https://www.irctc.com/");
	    }

	    @Test
	    public void handleMultipleWindows() throws InterruptedException {
	    	Thread.sleep(3000);

	        // 1. Store parent window handle
	        String parentWindow = driver.getWindowHandle();

	        // 2. Click first link -> opens Child1
	        driver.findElement(By.xpath("//a[contains(@href,'linkedin.com/company/irctcofficial')]")).click();

	        // 3. Switch to Child1
	        String child1 = switchToNewWindow(driver, Set.of(parentWindow));
	        wait.until(ExpectedConditions.titleContains("LinkedIn"));
	        System.out.println("Switched to Child1: " + driver.getTitle());

	        // 4. Click second link in Child1 -> opens Child2
	        driver.findElement(By.xpath("//a[contains(@href,'www.linkedin.com/redir/redirect?')]")).click();

	        // 5. Switch to Child2
	        String child2 = switchToNewWindow(driver, Set.of(parentWindow, child1));
	        wait.until(ExpectedConditions.titleContains("LinkedIn"));
	        System.out.println("Switched to Child2: " + driver.getTitle());

	        // 6. Perform any actions in Child2
	        // e.g., verify element
	        wait.until(ExpectedConditions.visibilityOfElementLocated(By.tagName("body")));

	        // 7. Switch back to Child1
	        driver.switchTo().window(child1);
	        System.out.println("Back to Child1: " + driver.getTitle());

	        // 8. Switch back to Parent
	        driver.switchTo().window(parentWindow);
	        System.out.println("Back to Parent: " + driver.getTitle());
	    }

	    @AfterMethod
	    public void tearDown() {
	        if (driver != null) {
	            driver.quit();
	        }
	    }

	    // Helper method
	    public static String switchToNewWindow(WebDriver driver, Set<String> excludeHandles) {
	        Set<String> allHandles = driver.getWindowHandles();
	        for (String handle : allHandles) {
	            if (!excludeHandles.contains(handle)) {
	                driver.switchTo().window(handle);
	                return handle;
	            }
	        }
	        return null;
	    }
	}


