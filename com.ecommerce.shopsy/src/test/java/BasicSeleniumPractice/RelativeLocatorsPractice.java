package BasicSeleniumPractice;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.locators.RelativeLocator;

public class RelativeLocatorsPractice {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://demoapps.qspiders.com/ui?scenario=1");;
		
		//------------toLeftOf----------
		
		//driver.findElement(By.xpath("//section[text()='Button']")).click();
		//driver.findElement(By.id("btn_two")).click();
		driver.findElement(By.xpath("//section[text()='X Path']")).click();
		driver.findElement(By.xpath("//section[text()='Login 1.0']")).click();
		Thread.sleep(2000);
		driver.findElement(RelativeLocator.with(By.tagName("input")).toLeftOf(By.xpath("//input[@type='password']"))).sendKeys("Mamatha");

		//--------------toRightOf---------
		
		driver.findElement(RelativeLocator.with(By.tagName("input")).toRightOf(By.className("p-3"))).sendKeys("mam123");
		
		//--------------above------------
		
		driver.findElement(By.xpath("//section[text()='Login 2.0']")).click();
		driver.findElement(RelativeLocator.with(By.tagName("input")).above(By.id("sibling2"))).sendKeys("Mamatha");
		
		//-------------below-------------

		driver.findElement(RelativeLocator.with(By.tagName("input")).below(By.id("sibling1"))).sendKeys("Mam123");
		
		//--------------near()-----------
		
		driver.findElement(RelativeLocator.with(By.id("sibling3Child1")).near(By.xpath("//input[@type='password']"))).click();
		
	}

}
