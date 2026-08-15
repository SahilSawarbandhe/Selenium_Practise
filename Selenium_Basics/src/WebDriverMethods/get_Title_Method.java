package WebDriverMethods;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class get_Title_Method {

	public static void main(String[] args) {
		// Launch the Browser
		WebDriver driver = new ChromeDriver();

		// Navigate to an App.
		driver.get("https://chatgpt.com/);");

		// Fetch the Title of the Webpage
		String t = driver.getTitle();
		System.out.println(t);
		System.out.println(driver.getTitle());

		driver.quit();
	}
}