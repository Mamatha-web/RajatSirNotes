package BasicSeleniumPractice;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class ActionsClass {

	public static void main(String[] args) {

		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.manage().window().maximize();
		driver.get("https://demo.guru99.com/test/simple_context_menu.html");
		
		Actions act = new Actions(driver);
		WebElement doubleClick = driver.findElement(By.xpath("//button[text()='Double-Click Me To See Alert']"));
		act.moveToElement(doubleClick).perform();
		act.doubleClick(doubleClick).perform();
		
		Alert al = driver.switchTo().alert();
		al.accept();
		
		WebElement rightClick = driver.findElement(By.xpath("//span[text()='right click me']"));
		act.contextClick(rightClick).perform();
		driver.findElement(By.xpath("//span[text()='Quit']")).click();
		al.accept();
		act.scrollByAmount(0, 500).perform();		

	}

}
