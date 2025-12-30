package BasicSeleniumPractice;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandlingWindow {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.manage().window().maximize();
		driver.get("https://demoapps.qspiders.com/ui?scenario=1");
		driver.findElement(By.xpath("//section[text()='Popups']")).click();
		driver.findElement(By.xpath("//section[text()='Browser Windows']")).click();
		
		driver.findElement(By.xpath("//h2[text()='Laptop']/following-sibling::button")).click();
//		
//		String parentId = driver.getWindowHandle();
//		Set<String> allIds = driver.getWindowHandles();
//		for(String id : allIds)
//		{
//			if(!id.equals(parentId))
//				driver.switchTo().window(id);
//		}
//		
//		driver.findElement(By.xpath("//button[text()='Add to Cart']")).click();
//		driver.close();
//		Thread.sleep(2000);
//		
		driver.findElement(By.xpath("//a[text()='Multiple Tabs']")).click();
		driver.findElement(By.xpath("//button[text()='Shop Now']")).click();
		
		Set<String> allIds2 = driver.getWindowHandles();
		for(String id2 : allIds2)
		{
			driver.switchTo().window(id2);
			Thread.sleep(2000);
			String title = driver.getTitle();
			System.out.println("Title of the Product : " + title );
			driver.close();
		}
		

		
		
	}

}
