package WebDriverMethods;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class navigate_Methods {

	public static void main(String[] args) throws InterruptedException {

		// Launch the browser
		WebDriver driver = new ChromeDriver();

		// Maximise the Window
		driver.manage().window().maximize();

		// navigate to the App
		driver.get("https://www.flipkart.com/");

		driver.navigate().to("https://chatgpt.com/");

		Thread.sleep(3000);

		// Identify login button and click it on
//		driver.findElement(By.xpath("//span[text()='login']")).click();

//		Thread.sleep(3000);

		// Navigate back to the previous Webpage
		driver.navigate().back();

		Thread.sleep(3000);

		driver.navigate().forward();

		Thread.sleep(3000);

		// Refresh the Webpage
		driver.navigate().refresh();

		Thread.sleep(3000);

		driver.quit();

	}
}