package WebDriverMethods;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class get_Method {

	public static void main(String[] args) {

		// Launch the Browser
		WebDriver driver = new ChromeDriver();

		// Navigating to an App.
		driver.get("https://www.facebook.com/");

		driver.get("https://chatgpt.com/");

		driver.quit();

	}
}