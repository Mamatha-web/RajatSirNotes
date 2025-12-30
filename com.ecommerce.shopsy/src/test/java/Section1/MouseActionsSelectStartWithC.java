package Section1;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class MouseActionsSelectStartWithC {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		Thread.sleep(2000);
		driver.get("https://www.flipkart.com/");
		Thread.sleep(2000);
		
		WebElement electronics = driver.findElement(By.xpath("//span[text()='Electronics']"));
		Thread.sleep(2000);
		
		Actions act = new Actions(driver);
		act.moveToElement(electronics).perform();
		act.click().perform();
		Thread.sleep(2000);
		WebElement cameras = driver.findElement(By.xpath("//a[text()='Cameras & Accessories']"));
		act.moveToElement(cameras).perform();		
		
	    List<WebElement> allcameras = driver.findElements(By.xpath("//a[@class='_3490ry']"));
	    for(WebElement e : allcameras) {
	    	String productName = e.getText();
	    	
	    	if(productName.startsWith("c"));
	    	{
	    		System.out.println(productName);
	    	}
	    	
	    	
	    }

	}

}
