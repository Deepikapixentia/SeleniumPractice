package xpathprac;

public class Xpathcontains_startswith {
	public static void main(String[] args) {
		
/*		<div class="dashboard">
		  <div class="widget widget-1">
		    <h3>Users</h3>
		    <button class="btn edit-btn">Edit</button>
		  </div>
		  <div class="widget widget-2">
		    <h3>Reports</h3>
		    <button class="btn edit-btn">Edit</button>
		  </div>
		  <div class="widget widget-3">
		    <h3>Analytics</h3>
		    <button class="btn edit-btn">Edit</button>
		  </div>
		  <div class="widget widget-4 active">
		    <h3>Settings</h3>
		    <button class="btn save-btn">Save</button>
		  </div>
		  <div class="notification" id="alert-1">
		    <span class="title">Warning</span>
		    <span class="message">Disk space low</span>
		  </div>
		  <div class="notification" id="alert-2">
		    <span class="title">Info</span>
		    <span class="message">Backup completed</span>
		  </div>
		</div>
		
    Tasks
       1.XPath for the Edit button inside the Reports widget only.
      //div[@class='widget widget-2']/child::button[@class='btn edit-btn'] 
      //h3[text()='Reports']//following-sibling::button[text()='Edit']  
 
       
       2.XPath using contains() to select the Settings widget.
       //div[contains(@class,'widget-4 active')]
       //div[contains(@class,'widget-4') and contains(@class,'active')] - good approach  
        
        
       3.XPath using starts-with() to select the Analytics widget.
       //div[starts-with(@class,'widget widget-3')]  
      
       4.XPath to select the Warning notification message using text().
       //span[text()='Disk space low']   

       5.XPath using both attribute and text to select the Info notification title.
        //span[@class='title' and text()='Info']
       //div[@id=alert-2']/child::span[text()='Info']  
       //div[@id='alert-2']/span[text()='Info'] 
                  
                 
*/
			}

}
