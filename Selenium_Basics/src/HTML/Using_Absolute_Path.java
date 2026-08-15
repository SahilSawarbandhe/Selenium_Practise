package HTML;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Using_Absolute_Path {

	public static void main(String[] args) throws InterruptedException {

		// Launch the browser
		WebDriver driver = new ChromeDriver();

		// Maximize the window
		driver.manage().window().maximize();

		// Navigate to the Application
		driver.get("file:///C:/Users/sahil/OneDrive/Desktop/New%20folder/page.html");

		// Identify the UN text field element
		WebElement un = driver.findElement(By.xpath("./html/body/input[1]"));

		// Pass the username
		un.sendKeys("Selenium");

		// Identify the password text field element
		WebElement ps = driver.findElement(By.xpath("./html/body/input[2]"));

		// Pass the password
		ps.sendKeys("password");

		// Identify login button and click on it.
		driver.findElement(By.xpath("./html/body/button[1]")).click();

		Thread.sleep(3000);

		driver.quit();

	}
}