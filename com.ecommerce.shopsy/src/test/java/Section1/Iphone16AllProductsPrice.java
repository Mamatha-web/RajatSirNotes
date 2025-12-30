package Section1;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Iphone16AllProductsPrice {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();
		Thread.sleep(2000);
		driver.manage().window().maximize();
		driver.get("https://www.flipkart.com/");
		Thread.sleep(2000);
		driver.findElement(By.xpath("//input[@class = 'Pke_EE']")).sendKeys("i phone 16");
		Thread.sleep(2000);
		driver.findElement(By.xpath("//button[@type='submit']")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//div[text()='Price -- High to Low']")).click();
		List<WebElement> pn = driver.findElements(By.xpath("//div[@class='KzDlHZ']"));
		List<WebElement> pp = driver.findElements(By.xpath("//div[@class = 'Nx9bqj _4b5DiR']"));
		for ( int i = 0; i<pn.size(); i++)
		{
			String pname = pn.get(i).getText();
			String pprice = pp.get(i).getText();
			System.out.println(pname + "->" +pprice);
		}
		
				

	}

}
