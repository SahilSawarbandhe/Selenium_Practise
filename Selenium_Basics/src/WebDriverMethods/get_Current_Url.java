package WebDriverMethods;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class get_Current_Url {

	public static void main(String[] args) {
		// launch the browser
		WebDriver driver = new ChromeDriver();

		// Navigate to the app
		driver.get("https://joinindianarmy.nic.in/Authentication.aspx");

		// title of the Webpage
		System.out.println(driver.getTitle());

		// fetch the current url of webpage
		String url = driver.getCurrentUrl();

		System.out.println("using variable : " + url);

		System.out.println(driver.getCurrentUrl());

		driver.quit();
	}
}