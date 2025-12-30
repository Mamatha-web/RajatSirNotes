package BasicSeleniumPractice;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandlingFrames {

	public static void main(String[] args) throws InterruptedException {

		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.manage().window().maximize();
		driver.get("https://demoapps.qspiders.com/ui?scenario=1");
		driver.findElement(By.xpath("//section[text()='Frames']")).click();
		driver.findElement(By.xpath("//section[text()='iframes']")).click();

		//------------------------------ defaultFrame
		Thread.sleep(2000);
		driver.switchTo().frame(0);
		driver.findElement(By.xpath("//input[@id='username']")).sendKeys("abc", Keys.TAB, "abc@123", Keys.ENTER);

		// ------------------------------nestedFrame
		driver.findElement(By.xpath("//a[text()='Nested iframe']")).click();
		driver.switchTo().frame(0);
		Thread.sleep(2000);
		driver.switchTo().parentFrame();
		Thread.sleep(2000);
		driver.switchTo().frame(0);
		Thread.sleep(2000);
		driver.switchTo().frame(0);
		driver.findElement(By.xpath("//input[@name='email']")).sendKeys("Admin@gmail.com");
		driver.findElement(By.xpath("//input[@type='password']")).sendKeys("Admin@1234");
		driver.findElement(By.id("confirm-password")).sendKeys("Admin@1234");
		driver.findElement(By.id("submitButton")).click();
		
		//-------------------------------------multipleFrame
		Thread.sleep(2000);
		driver.switchTo().defaultContent();
		driver.findElement(By.xpath("//a[text()='Multiple iframe']")).click();

		Thread.sleep(2000);
		driver.switchTo().frame(0);
		driver.findElement(By.xpath("//input[@id='email']")).sendKeys("Admin@gmail.com", Keys.TAB, "Admin@1234",
				Keys.TAB, "Admin@1234", Keys.ENTER);

		driver.switchTo().defaultContent();
		driver.switchTo().frame(1);
		driver.findElement(By.xpath("//input[@id='username']")).sendKeys("SuperAdmin@gmail.com", Keys.TAB,
				"SuperAdmin@1234", Keys.ENTER);

		//----------------------------------nested with multipleframe
		Thread.sleep(2000);
		driver.switchTo().defaultContent();
		driver.findElement(By.xpath("//a[text()='Nested with Multiple iframe']")).click();

		Thread.sleep(2000);
		driver.switchTo().frame(0);
		Thread.sleep(2000);
		driver.switchTo().frame(0);
		Thread.sleep(2000);
		driver.switchTo().frame(0);
		driver.findElement(By.xpath("//input[@id='email']")).sendKeys("Admin@gmail.com");

		Thread.sleep(2000);
		driver.switchTo().parentFrame();
		Thread.sleep(2000);
		driver.switchTo().frame(1);
		driver.findElement(By.xpath("//input[@type='password']")).sendKeys("Admin@1234");

		Thread.sleep(2000);
		driver.switchTo().parentFrame();
		Thread.sleep(2000);
		driver.switchTo().frame(2);
		driver.findElement(By.xpath("//input[@id='confirm']")).sendKeys("Admin@1234");

		Thread.sleep(2000);
		driver.switchTo().parentFrame();
		Thread.sleep(2000);
		driver.switchTo().frame(3);
		driver.findElement(By.xpath("//button[text()='Submit']")).click();

		driver.close();

	}
}