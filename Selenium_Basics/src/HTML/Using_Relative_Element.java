package HTML;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Using_Relative_Element {

	public static void main(String[] args) throws InterruptedException {

		// Launch the browser
		WebDriver driver = new ChromeDriver();

		/// maximize the Window
		driver.manage().window().maximize();

		// navigate to the Application
		driver.get("file:///C:/Users/sahil/OneDrive/Desktop/New%20folder/page.html");

		// "find the UN TF and pass the text "
		driver.findElement(By.xpath("//input[1]")).sendKeys("Selenuim");

		// Find the password tf and pass the text

		driver.findElement(By.xpath("//input[2]")).sendKeys("password");

		// Find the login
		driver.findElement(By.xpath("//button[1]")).click();

		Thread.sleep(3000);

		// Close the Browser
		driver.quit();

	}
}