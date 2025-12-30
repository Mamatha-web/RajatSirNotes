package BasicSeleniumPractice;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class DirectLocators {

	public static void main(String[] args) throws InterruptedException {

//		WebDriver driver = new ChromeDriver();
//		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
//		driver.manage().window().maximize();
//		driver.get("https://demoapps.qspiders.com/ui?scenario=1");
//		
//		driver.findElement(By.id("name")).sendKeys("Mamatha");
//		driver.findElement(By.className("bg-gray-50")).sendKeys("mamatha@dream17");
//		driver.findElement(By.name("password")).sendKeys("mamatha123");
//		driver.findElement(By.xpath("//section[text()='Link']")).click();
//		driver.findElement(By.linkText("Cancellation & Returns General Policy Security Policy")).click();
//		Thread.sleep(1000);
//		Navigation nav = driver.navigate();
//		nav.back();
//		Thread.sleep(1000);
//		driver.findElement(By.partialLinkText("Policy")).click();
//		
//		driver.close();
//		
		WebDriver driver2 = new ChromeDriver();
		driver2.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver2.manage().window().maximize();
		driver2.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		
		//svg tags
		//1st way index
		Thread.sleep(3000);
		driver2.findElement(By.xpath("(//*[local-name()='svg'])[2]")).click();
		//2nd way childNodes
		Thread.sleep(3000);
		//driver2.findElement(By.xpath("//*[local-name()='svg']/*[name()='g']/*[name()='path']")).click();
		
		
		
	}

}
