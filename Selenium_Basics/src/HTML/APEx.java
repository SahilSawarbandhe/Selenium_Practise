package HTML;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class APEx {

	public static void main(String[] args) throws InterruptedException {

		// Launch the Browser
		WebDriver driver = new ChromeDriver();

		// Maximize the Window
		driver.manage().window().maximize();

		// Navigate to the APP
		driver.get("https://www.medplusmart.com/");

		// Identify search bar and add text
		WebElement tf = driver.findElement(By.xpath("./html/body/div/div/main/div[2]/div/div[1]/div/div/div/div/div"));

		tf.sendKeys("zerodol sp tab" + Keys.ENTER);

		// Click on search button
		WebElement s = driver.findElement(By.xpath("./html/body/div/div/main/div[2]/div/div[1]/div/div/div/div/button"));

		s.click();

		Thread.sleep(3000);

		driver.quit();

	}
}