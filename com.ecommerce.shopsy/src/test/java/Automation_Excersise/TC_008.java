package Automation_Excersise;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class TC_008 {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://automationexercise.com/");

		// Home Page
		WebElement homePage = driver.findElement(By.xpath("//a[text() =' Home']"));
		System.out.println(homePage.isDisplayed()?"Home Page Visible":"Home Page Not visible");
		
		driver.findElement(By.xpath("//a[text()=' Products']")).click();
		WebElement allProductText = driver.findElement(By.xpath("//h2[text()='All Products']"));
		if(allProductText.isDisplayed())
		{
			System.out.println("user is navigated to ALL PRODUCTS page successfully");
		}
		else
		{
			System.out.println("User unable to navigate to All PRODUCTS page");
		}
		
		Thread.sleep(2000);
		//All products
		driver.findElement(By.xpath("//i[@class='fa fa-plus-square']")).click();
		//Details
		
		String ExpectedProductDetailUrl = "https://automationexercise.com/product_details/1";
		String ActualProductDetailUrl = driver.getCurrentUrl();
		System.out.println(ExpectedProductDetailUrl.equals(ActualProductDetailUrl)?"landed to product detail page":"not landed in product detail page");
		WebElement pName = driver.findElement(By.xpath("//h2[text()='Blue Top']"));
		WebElement category = driver.findElement(By.xpath("//p[text()='Category: Women > Tops']"));
		WebElement availability = driver.findElement(By.xpath("//b[text()='Availability:']"));
		WebElement condition = driver.findElement(By.xpath("//b[text()='Condition:']"));
		WebElement brand = driver.findElement(By.xpath("//b[text()='Brand:']"));
		
		System.out.println(pName.isDisplayed()?"ProductName is Displayed":"not displayed");
		System.out.println(category.isDisplayed()?"Category is Displayed":"not displayed");
		System.out.println(availability.isDisplayed()?"availability is Displayed":"not displayed");
		System.out.println(condition.isDisplayed()?"condition is Displayed":"not displayed");
		System.out.println(brand.isDisplayed()?"brand is Displayed":"not displayed");
		
	}

}
