package WebDriverMethods;

import org.openqa.selenium.Dimension;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class manage_Methods {

	public static void main(String[] args) throws InterruptedException {

		// Launch the Browser
		WebDriver driver = new ChromeDriver();

		// Navigate to the App
		driver.get("https://joinindianarmy.nic.in/Authentication.aspx");

		// Maximize the Window
		driver.manage().window().maximize();

//		Thread.sleep(3000);

		// Minimize the Window
		driver.manage().window().minimize();

//		Thread.sleep(3000);

//		// Fullscreen the Window
		driver.manage().window().fullscreen();

		// Fetch the size of the particular webpage
		System.out.println(driver.manage().window().getSize());
		Dimension d = driver.manage().window().getSize();
		System.out.println(d);// (width,height)

		// Fetch the width of the webpage
		int w = d.getWidth();
		System.out.println(w);

		// Fetch the height of the webpage
		int h = d.getHeight();
		System.out.println(h);

		// Fetch the position of the webpage
		System.out.println(driver.manage().window().getPosition());
		Point p = driver.manage().window().getPosition();
		System.out.println(p);

		// Fetch the x-axis
		int x = p.getX();
		System.out.println("X-Axis" + x);

		// Fetch the y-axis
		int y = p.getY();
		System.out.println("Y-Axis" + y);

		driver.quit();

	}
}