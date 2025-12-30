package Section1;

import org.openqa.selenium.Dimension;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver.Navigation;
import org.openqa.selenium.chrome.ChromeDriver;

public class LaunchingBrowser {

	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver = new ChromeDriver();
		Thread.sleep(2000);
		driver.get("https://www.facebook.com/");
		Thread.sleep(2000);
		driver.manage().window().maximize();
		Thread.sleep(2000);
		driver.manage().window().minimize();
		Thread.sleep(2000);	
		driver.manage().window().maximize();
		Thread.sleep(2000);
		driver.manage().window().setSize(new Dimension (400,600));
		Thread.sleep(2000);
		driver.manage().window().setPosition(new Point(300,500));
		Thread.sleep(2000);
		Navigation nav = driver.navigate();
		nav.to ("https://www.instagram.com/");
		nav.back();
		nav.forward();
		nav.refresh();
		
		
		
	}

}
