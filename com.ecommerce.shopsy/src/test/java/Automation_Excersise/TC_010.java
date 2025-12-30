package Automation_Excersise;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class TC_010 {

	public static void main(String[] args) {

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://automationexercise.com/");

		// Home Page
		WebElement homePage = driver.findElement(By.xpath("//a[text() =' Home']"));
		System.out.println(homePage.isDisplayed()?"Home Page Visible":"Home Page Not visible");
		
		WebElement subScriptionText = driver.findElement(By.xpath("//h2[text()='Subscription']"));
		Actions act = new Actions(driver);
		act.scrollToElement(subScriptionText);
		
		driver.findElement(By.xpath("//input[@id='susbscribe_email']")).sendKeys("mamathas2424@gmail.com");
		driver.findElement(By.xpath("//i[@class='fa fa-arrow-circle-o-right']")).click();
		WebElement successfullyMsg = driver.findElement(By.xpath("//div[text()='You have been successfully subscribed!']"));
		System.out.println(successfullyMsg.isDisplayed()?"'You have been successfully subscribed!' is visible":"'You have been successfully subscribed!' is visible");

	}

}
