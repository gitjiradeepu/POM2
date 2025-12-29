 package utility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Reporter;

public class Baseclass {
//driver

	public static WebDriver driver;

	// Open app
	public static void openApplication() {
		driver = new ChromeDriver();
		driver.navigate().to("https://ctcorphyd.com/SureshIT/login.php");
		Reporter.log("Application Opend"); // adding testng [print kosam we use ]
		System.out.println("Application Opend");
	}

//close app
	public static void closeApplication() {
		driver.quit();
		Reporter.log("Application closed");
		System.out.println("Application closed");

	}

}
