package Section1;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FirstProduct_iphone16 {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		Thread.sleep(2000);
		driver.manage().window().maximize();
		driver.get("https://www.flipkart.com/");
		Thread.sleep(2000);
		WebElement searchBar = driver.findElement(By.xpath("//input[@class = 'Pke_EE']"));
		Thread.sleep(2000);
		searchBar.sendKeys("i phone 16");
		Thread.sleep(2000);
		driver.findElement(By.xpath("//button[@type='submit']")).click();
		Thread.sleep(2000);
		List<WebElement> products = driver.findElements(By.xpath("//div[@class='KzDlHZ']"));
		products.get(0).click();
		driver.close();
		

	}

}
