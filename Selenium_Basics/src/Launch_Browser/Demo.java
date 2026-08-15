package Launch_Browser;

import org.openqa.selenium.chrome.ChromeDriver;

public class Demo {

	public static void main(String[] args) {

		// Launch the Chrome Browser
		ChromeDriver driver = new ChromeDriver();

		// Launch the Edge Browser
//		EdgeDriver driver2 = new EdgeDriver();

		// Launch the Firefox Browser
//		FirefoxDriver driver3 = new FirefoxDriver();

		// Launch Safari Browser
//		SafariDriver driver4 = new SafariDriver();

		// Launch Opera Browser
		//OperaDriver driver5 =new OperaDriver();

		// Upcast browser Specific Classes to Webdriver <<i>> ref variable
		// To Achieve Cross Browser Testing
//		WebDriver driver6 = new ChromeDriver();

//		driver1.quit();

//		driver2.quit();

//		driver3.quit();

//		driver6.quit();

		// Launch the Browser
//		WebDriver driver = new EdgeDriver();

		driver.quit();

	}
}