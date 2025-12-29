package testscript;

import org.testng.annotations.Test;

import page.Loginpage;
import page.Logoutpage;
import page.Verifypage;
import utility.Baseclass;

public class TC0011 {
	@Test
	public static void tc0011() { 
		// test steps

		Baseclass.openApplication(); // obejct creation avasaram lekunda main class lo unnan object tho manam access chestahm 
		Verifypage.verifyTitle("HRMS");// title 

		Loginpage.login("sureshit", "sureshit"); // variables  un and pw we provided but not values 
		Verifypage.verifyTitle("OrangeHRM - New Level of HR Management");

		Logoutpage.logout();
		Baseclass.closeApplication();

	}

}
