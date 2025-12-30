package Automation_Excersise;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class TC_009 {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://automationexercise.com/");

		// Home Page
		WebElement homePage = driver.findElement(By.xpath("//a[text() =' Home']"));
		System.out.println(homePage.isDisplayed() ? "Home Page Visible" : "Home Page Not visible");

		driver.findElement(By.xpath("//a[text()=' Products']")).click();
		WebElement allProductText = driver.findElement(By.xpath("//h2[text()='All Products']"));
		if (allProductText.isDisplayed()) {
			System.out.println("user is navigated to ALL PRODUCTS page successfully");
		} else {
			System.out.println("User unable to navigate to All PRODUCTS page");
		}

		WebElement searchText = driver.findElement(By.xpath("//input[@placeholder='Search Product']"));
		System.out.println(
				searchText.isDisplayed() ? "'SEARCHED PRODUCTS' is visible" : "'SEARCHED PRODUCTS' is invisible");
		driver.findElement(By.xpath("//input[@id='search_product']")).sendKeys("T-Shirt");
		driver.findElement(By.xpath("//button[@type ='button']")).click();

		List<WebElement> allProducts = driver.findElements(By.partialLinkText("T-Shirt"));

		if (allProducts.isEmpty()) {
			System.out.println("❌ No products found for 'T-Shirt'");
		} else {
			System.out.println("✅ Total products found: " + allProducts.size());
		}
		
		for (WebElement productName : allProducts) {
		productName.getText();
		}

	}

}
