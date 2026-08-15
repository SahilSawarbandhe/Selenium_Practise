package WebDriverMethods;

import org.openqa.selenium.Dimension;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Setting_Window_Size {

	public static void main(String[] args) {
		// Launch the Browser
		WebDriver driver = new ChromeDriver();

		// Maximize the Window
		driver.manage().window().maximize();

		// Navigate to WEBPAGE
		driver.get("https://www.joinindiannavy.gov.in/en");

		// Fetch the size
		System.out.println("Before setting size " + driver.manage().window().getSize());

		// Set the size of the window
		Dimension d = new Dimension(700, 800);

		driver.manage().window().setSize(d);
		//driver.manage().window().set;

		// Fetch the size
		System.out.println("After setting size " + driver.manage().window().getSize());

		// fetch the position
		System.out.println("Before setting position " + driver.manage().window().getPosition());

		Point p = new Point(100, 200);// (x,y)
		driver.manage().window().setPosition(p);

		// fetch the position
		System.out.println("After settting position" + driver.manage().window().getPosition());

		driver.quit();

	}
}