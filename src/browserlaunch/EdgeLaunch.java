package browserlaunch;

import org.openqa.selenium.edge.EdgeDriver;

public class EdgeLaunch {

	public static void main(String[] args) {
		
		// edge driver file path - to overcome the error
 System.setProperty("webdriver.edge.driver", 
		            "C:\\Users\\dlakkamraju\\Downloads\\edgedriver_win64\\msedgedriver.exe");

		        // Launch Edge browser
		       new EdgeDriver();
		       
//error org.openqa.selenium.SessionNotCreatedException (tried 4.29 to 4.25 versions same error)
//This version of Microsoft Edge WebDriver only supports Microsoft Edge version 120 Current browser version is 138.0.3351.109 	       
		      
 }		
}


