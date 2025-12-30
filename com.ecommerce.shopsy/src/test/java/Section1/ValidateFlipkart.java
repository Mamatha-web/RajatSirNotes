package Section1;

import org.openqa.selenium.Dimension;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver.Navigation;
import org.openqa.selenium.chrome.ChromeDriver;

public class ValidateFlipkart {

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
		driver.get("https://www.flipkart.com/");
		Thread.sleep(2000);
		driver.manage().window().setPosition(new Point(300,400));
		Thread.sleep(2000);
		driver.manage().window().maximize();
		Thread.sleep(2000);
		Navigation nav = driver.navigate();
		nav.back();
		nav.forward();
		nav.refresh();
		
		driver.close();
		String expectedUrl = "https://www.flipkart.com/";
		String actualUrl = driver.getCurrentUrl();
		
		Thread.sleep(2000);
		
		if(actualUrl.equals(expectedUrl)) {
			System.out.println("Page displayed");
		}
		else {
			System.out.println("page not displayed");
		}
		
		driver.close();
		
		
		
		
		

	}

}
