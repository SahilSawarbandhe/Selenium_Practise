package HTML;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class RPEx {

	public static void main(String[] args) throws InterruptedException {

		// Launch the browser
		WebDriver driver = new EdgeDriver();

		// Maximize the Window
		driver.manage().window().maximize();

		// Navigate to the APP
		driver.get("https://www.youtube.com/");

		driver.findElement(By.xpath("(//input)[1]")).sendKeys("o beliya song");

		driver.findElement(By.xpath("(//button)[8]")).click();

		Thread.sleep(3000);

		driver.quit();

	}
}