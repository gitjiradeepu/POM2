package page;

import org.testng.Reporter;

import utility.Baseclass;

public class Verifypage extends Baseclass {
	// fun:Verify
	// Verify Title()
	public static void verifyTitle(String title) { // passed the parameter here in this method for verify page not in logout page 
		if(driver.getTitle().equals(title)) {
			Reporter.log("Title matched");
		
		}
		else
		{
			Reporter.log("Title not matched");
			System.out.println("Title not matched");
			Reporter.log(driver.getTitle());
			
		}
		
	}

}
