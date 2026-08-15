package WebDriverMethods;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class get_Page_Source {

	public static void main(String[] args) {
		// launch the browser
		WebDriver driver = new ChromeDriver();

		// Navigate to an app
		driver.get("https://joinindianarmy.nic.in/Authentication.aspx");

		// Fetch the Source code of the app
		String code = driver.getPageSource();

		System.out.println(code);

		driver.quit();

	}
}