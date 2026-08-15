package WebDriverMethods;

import java.time.Duration;

import org.openqa.selenium.Dimension;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class PRACTISEWDM {

	public static void main(String[] args) {

		// Launch the browser
		WebDriver driver = new ChromeDriver();

		// Maximize the Window
		driver.manage().window().maximize();

		// Minimize the Window
		driver.manage().window().minimize();

		//FullScreen the Window
		driver.manage().window().fullscreen();

		// Implicit Wait
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		// NAvigate to APP
		driver.get("https://www.flipkart.com/");

		driver.getTitle();

		driver.getPageSource();

		driver.getCurrentUrl();

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		driver.manage().window().getSize();

		driver.manage().window().setSize(new Dimension(100,200));

		driver.manage().window().setPosition(new Point(100,300));

		driver.manage().window().getPosition();

		driver.navigate().back();

		driver.navigate().forward();

		driver.navigate().refresh();

		driver.navigate().to("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");

		driver.navigate().to("https://www.youtube.com/");

		driver.close();

		driver.quit();

	}
}