package page;

import org.openqa.selenium.By;
import org.testng.Reporter;

import utility.Baseclass;

//Objects Elements
public class Loginpage  extends Baseclass {
	 
	static By txt_loginname = By.name("txtUserName");// By Return type without page factory
	static By txt_password = By.name("txtPassword");
	static By btn_login = By.name("Submit");
//Functionalities 
	public static void login(String un,String pw){ // in method am providing / pass the parameter like method overiding concept we are using 
		driver.findElement(txt_loginname).sendKeys(un);
		driver.findElement(txt_password).sendKeys(pw);
		driver.findElement(btn_login).click();
		
		
		
		Reporter.log("Login Completed");
	}
	

	
	

}
