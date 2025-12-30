package Section1;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

public class HandlingAlertPopup {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.manage().window().maximize();
		driver.get("https://demoapps.qspiders.com/ui?scenario=1");
		
		driver.findElement(By.xpath("//section[text()='Popups']")).click();
		driver.findElement(By.xpath("//section[text()='Javascript']")).click();
		
		
		driver.findElement(By.xpath("//td[text()='Levis Shirt']/preceding-sibling::td/input")).click();
		driver.findElement(By.xpath("//button[text()='Delete']")).click();
		
		Alert al = driver.switchTo().alert();
		Thread.sleep(2000);
		String alertmessage =  al.getText();
		System.out.println(alertmessage);
		al.accept();
		
		driver.findElement(By.xpath("//a[text()='Prompt']")).click();
		Thread.sleep(2000);
		//
		//WebDriverWait wait = new WebDriverWait(driver, Duration)
		
		driver.findElement(By.xpath("//td[text()='APPLEIPhone']/preceding-sibling::td//input[@type='checkbox']")).click();
		
		
		driver.findElement(By.xpath("//button[text()='Delete']")).click();
		
		Alert al2 = driver.switchTo().alert();
		al2.sendKeys("Delete it");
		Thread.sleep(2000);
		al2.accept();
		

	}

}
