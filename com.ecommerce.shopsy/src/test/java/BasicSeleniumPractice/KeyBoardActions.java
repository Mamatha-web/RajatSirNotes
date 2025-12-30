package BasicSeleniumPractice;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class KeyBoardActions {

	public static void main(String[] args) throws InterruptedException {

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://demoapps.qspiders.com/ui?scenario=1");;
		
		Actions act = new Actions(driver);
		WebElement mouse = driver.findElement(By.xpath("//section[text()='Mouse Actions']"));
		act.moveToElement(mouse).perform();
		mouse.click();
		Thread.sleep(3000);
		driver.findElement(By.xpath("//section[text()='Drag & Drop']")).click();
		driver.findElement(By.xpath("//a[text()='Drag Position']")).click();
		
		WebElement from = driver.findElement(By.xpath("//div[text()='Mobile Charger']"));
		WebElement to = driver.findElement(By.xpath("//div[text()='Mobile Accessories']/.."));
		act.dragAndDrop(from, to).perform();
		
		driver.findElement(By.xpath("//section[text()='Web Elements']")).click();
		driver.findElement(By.xpath("//section[text()='Text Field']")).click();
		WebElement name = driver.findElement(By.id("name"));
		//act.moveToElement(name).click().sendKeys("Mamatha").perform();
		
		act.moveToElement(name).click().keyDown(Keys.SHIFT).sendKeys("mamatha").keyUp(Keys.SHIFT).perform();
		driver.findElement(By.xpath("(//*[local-name()='svg'])[10]")).click();
		
		
		
		driver.findElement(By.xpath("//section[text()='Scroll']")).click();
		driver.findElement(By.xpath("(//section[text()='Scroll'])[2]")).click();
		driver.findElement(By.linkText("Open In New Tab")).click();
		
		//driver.findElement(By.linkText("Horizontal")).click();
		//driver.findElement(By.linkText("Open In New Tab")).click();
		//act.scrollByAmount(500, 0);
		
		String parentId = driver.getWindowHandle();
		Set<String> allIds = driver.getWindowHandles();
		for(String id : allIds)
		{
			if(!id.equals(parentId))
				driver.switchTo().window(id);
		}
		
		Thread.sleep(2000);
		WebElement ele = driver.findElement(By.xpath("//span[text()='I have read all the terms and conditions']"));
		act.scrollToElement(ele);
	}

}
