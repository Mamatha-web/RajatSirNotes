package Section1;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandlingWindowsPrintAllTitle {

	public static void main(String[] args) throws InterruptedException {

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://demoapps.qspiders.com/ui?scenario=1");
		
		driver.findElement(By.xpath("//section[text()='Popups']")).click();
		driver.findElement(By.xpath("//section[text()='Browser Windows']")).click();
		
	    driver.findElement(By.xpath("//a[text()='Multiple Tabs']")).click();		
	    driver.findElement(By.xpath("//button[text()='Shop Now']")).click();
	    
	    //String parentId = driver.getWindowHandle();
	    Set<String> allIds = driver.getWindowHandles();
	    
	    for(String id : allIds)
	    {
	    	driver.switchTo().window(id);
	    String title = driver.getTitle();
		System.out.println("The title is : "+ title );
		driver.close();
	    Thread.sleep(2000);
	    }
	}


}