package WebDriverMethods;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class close_And_Quit {

	public static void main(String[] args) throws InterruptedException {

		// Launch the Browser
		WebDriver driver = new ChromeDriver();

		// Maximize the window
		driver.manage().window().maximize();

		// Navigate to the url
		driver.get("https://www.flipkart.com/");

		Thread.sleep(5000);

		driver.close();

		Thread.sleep(5000);

		driver.quit();
	}
}