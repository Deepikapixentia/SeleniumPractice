package xpathprac;

public class XpathTasks {
	public static void main(String[] args) {
		/*		
		<div class="app">
		  <div class="card card-1 active">
		    <h2>Profile</h2>
		    <button class="btn edit-btn">Edit</button>
		    <input type="checkbox" id="profile-check" checked>
		  </div>
		  <div class="card card-2">
		    <h2>Settings</h2>
		    <button class="btn edit-btn">Edit</button>
		    <input type="checkbox" id="settings-check">
		  </div>
		  <div class="card card-3 active">
		    <h2>Reports</h2>
		    <button class="btn edit-btn">Edit</button>
		    <input type="checkbox" id="reports-check">
		  </div>
		  <div class="notifications">
		    <div class="notification" id="alert-1">
		      <span class="title">Warning</span>
		      <span class="message">Disk space low</span>
		    </div>
		    <div class="notification" id="alert-2">
		      <span class="title">Info</span>
		      <span class="message">Backup completed</span>
		    </div>
		    <div class="notification" id="alert-3">
		      <span class="title">Error</span>
		      <span class="message">Connection lost</span>
		    </div>
		  </div>
		  <ul class="menu">
		    <li id="home">Home</li>
		    <li id="dashboard">Dashboard</li>
		    <li id="reports">Reports</li>
		    <li id="settings">Settings</li>
		  </ul>
		</div>
		
		
		1.Select the Edit button inside the Reports card using following-sibling or child axes.
		//h2[text()='Reports']/following-sibling::button[text()='Edit']
		//h2[text()='Reports']/following-sibling::button[@class='btn edit-btn']

		//div[@class='card card-3 active']/child::button[text()='Edit']
		//div[@class='card card-3 active']/child::button[@class='btn edit-btn']
		//div[contains(@class,'card-3')]/child::button[text()='Edit']
		
		2.Select the checkbox inside the Profile card using attribute only
		//input[@id='profile-check']
		//input[@type='checkbox' and @id='profile-check']
		
		3.Select the Settings card div using contains() for multiple classes.
		//div[contains(@class,'card') and contains(@class,'card-2')]
		
		4. Select the Profile card div using starts-with().
		//div[starts-with(@class,'card card-1')]
		
		5. Select the last notification message using last().
		//div[@class='notification']/span[@class='message'][last()]  last message
		//div[@class='notification'][last()] - last notification tab
		 //div[@class='notification'][last()]/span[@class='message']

		
		6. Select the Warning notification message using text().
		//span[text()='Disk space low']
		
		7. Select the Info notification title using both attribute and text()
		//div[@id='alert-2']/span[@class='title' and text()='Info']
		
		8. Select the Dashboard menu item using position()
		//ul[@class='menu']/child::li[position()=2]
		//ul[@class='menu']/li[position()=2]
		 //div[@class='notification'][2]/span[@class='message']

		
		9. Select the Reports menu item using preceding-sibling:: from the Settings menu item
		//li[@id='settings']/preceding-sibling::li[last()]
		
		10. Select Error notification message using logical OR in XPath (title='Error' or message='Connection lost')
		//div[@class='notification']/span[( @class='title' and text()='Error') 
	     or (@class='message' and text()='Connection lost')]
	    		 
	    Task 11: Nested XPath + Axes 
	  //div[@class='card card-3 active']//button[text()='Edit']
	  //div[@class='card card-3 active']/descendant::button[text()='Edit']
	  //div[@class='card card-3 active']/following::button[text()='Edit] -Better not to use following:: here for nested selection.
	  //div[@class='card card-3 active']/child::div[@class='buttons']/child::button[text()='Edit']
	   
	  normalize-space() is an XPath function/method. 
	  What it does:
          It removes leading and trailing spaces.
          It also replaces multiple spaces between words with a single space.
          //button[contains(normalize-space(text()),'Login')]

	   
	   
	    
*/
	}

}
