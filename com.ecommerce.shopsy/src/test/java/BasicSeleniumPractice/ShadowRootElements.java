package BasicSeleniumPractice;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.SearchContext;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class ShadowRootElements {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		//driver.get("https://demoapps.qspiders.com/ui?scenario=1");
		
		//Open Shadow
//		driver.findElement(By.xpath("//section[text()='Shadow Root Elements']")).click();
//		driver.findElement(By.xpath("//section[text()='Shadow Root']")).click();
//		Thread.sleep(2000);
//		SearchContext shadow_host = driver.findElement(By.xpath("//form/div[1]")).getShadowRoot();
//		Thread.sleep(2000);
//		shadow_host.findElement(By.cssSelector("input[type='text']")).sendKeys("mamatha");
//		
		//Closed Shadow
		driver.get("https://demoapps.qspiders.com/ui/shadow/closed?sublist=1");
	//	driver.findElement(By.linkText("Close Shadow Root")).click();
		driver.findElement(By.xpath("//h1[text()='Login']")).click();
		
		Actions act = new Actions(driver);
		act.sendKeys(Keys.TAB).perform();
		act.sendKeys("mamatha").perform();
		act.sendKeys(Keys.TAB).perform();
		act.sendKeys("mamatha123").perform();
			
		
		

	}

}
