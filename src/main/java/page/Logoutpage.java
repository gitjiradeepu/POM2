package page;

import org.openqa.selenium.By;
import org.testng.Reporter;

import utility.Baseclass;

public class Logoutpage extends Baseclass 
{
	// Objects
	static By link_logout = By.linkText("Logout");

	// Functionalties
	public static void logout()// no parameter 
	{
		driver.findElement(link_logout).click();
		Reporter.log("Logout Completed");
	}
}
