package BasicSeleniumPractice;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Synchronization {

	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		
		//implicit wait
		//driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		
		//explicit wait
		WebElement searchStore = driver.findElement(By.id("small-searchterms"));
		
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(15));
		wait.until(ExpectedConditions.elementToBeClickable(searchStore));
		
		driver.findElement(By.id("small-searchterms")).sendKeys("COMPUTER");
		driver.findElement(By.xpath("//input[@value='Search']")).click();
		
		WebElement SearchText = driver.findElement(By.xpath("//h1[text()='Search']"));
		wait.until(ExpectedConditions.visibilityOf(SearchText));
		
		driver.navigate().back();
		
		//fluent wait
		FluentWait fWait = new FluentWait(driver);
		fWait.pollingEvery(Duration.ofSeconds(1));
		fWait.withTimeout(Duration.ofSeconds(15));
		fWait.until(ExpectedConditions.elementToBeClickable(searchStore));
		
		driver.findElement(By.id("small-searchterms")).sendKeys("mouse");
		driver.findElement(By.xpath("//input[@value='Search']")).click();
		
		fWait.until(ExpectedConditions.visibilityOf(SearchText));
	}

}
