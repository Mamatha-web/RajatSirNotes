package Automation_Excersise;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class TC_002 {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://automationexercise.com/");

		// Home Page
		WebElement homePage = driver.findElement(By.xpath("//a[text() =' Home']"));
		System.out.println(homePage.isDisplayed()?"Home Page Visible":"Home Page Not visible");

		driver.findElement(By.xpath("//a[text()=' Signup / Login']")).click();
		driver.findElement(By.xpath("//input[@data-qa='login-email']")).sendKeys("mamathas2424@gmail.com");
		driver.findElement(By.xpath("//input[@data-qa='login-password']")).sendKeys("Mamatha@dream17");
		driver.findElement(By.xpath("//button[text()='Login']")).click();

		WebElement loggedIn = driver.findElement(By.xpath("//a[text()=' Logged in as ']"));
		if (loggedIn.isDisplayed()) {
			System.out.println("'Logged in as username' is visible");
		} else {
			System.out.println(" 'Logged in as username' is invisible");
		}

		driver.findElement(By.xpath("//a[text()=' Delete Account']")).click();

		WebElement accountDeleted = driver.findElement(By.xpath("//b[text()='Account Deleted!']"));
		if (accountDeleted.isDisplayed()) {
			System.out.println("'ACCOUNT DELETED!' is visible ");
		} else {
			System.out.println("'ACCOUNT DELETED!' is invisible");
		}

		driver.findElement(By.xpath("//a[text()='Continue']")).click();

	}

}
