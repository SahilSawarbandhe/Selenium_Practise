package HTML;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class PRACTISEPATH {

	public static void main(String[] args) throws InterruptedException {

		//Launch the Browser
		WebDriver driver =new ChromeDriver();

		//Maximize the Window
		driver.manage().window().maximize();

		//Implicit Wait
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		driver.get("https://www.flipkart.com/");

		driver.findElement(By.xpath("//input[@type=\"text\"]"));

		driver.navigate().back();

		Thread.sleep(3000);

		driver.findElement(By.xpath("//a[text()='Become a Seller']"));

		driver.navigate().back();

		Thread.sleep(3000);

		driver.findElement(By.xpath("//a[text()='Cart']"));

		driver.navigate().back();

		Thread.sleep(3000);

		driver.findElement(By.xpath("//span[text()='Login']"));

		driver.navigate().back();

		Thread.sleep(3000);

		driver.findElement(By.xpath(""));

	}
}