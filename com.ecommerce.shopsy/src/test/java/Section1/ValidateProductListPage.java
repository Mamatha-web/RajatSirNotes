package Section1;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class ValidateProductListPage {

	public static void main(String[] args) throws InterruptedException {
		String expectedTitle ="Iphone 16";
		ChromeDriver driver = new ChromeDriver();
		Thread.sleep(2000);
		driver.manage().window().maximize();
		Thread.sleep(2000);
		driver.get("https://www.flipkart.com/");
		Thread.sleep(2000);
		driver.findElement(By.className("Pke_EE")).sendKeys("i phone 16");
		Thread.sleep(2000);
		driver.findElement(By.className("_2iLD__")).click();
		Thread.sleep(2000);
		
		String actualTitle = driver.getTitle();
		
		if (actualTitle.contains(expectedTitle))
			System.out.println("Page displayed");
		else
			System.out.println("page not displayed");
			driver.close();
   }

}
