package Automation_Excersise;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class TC_001 {

	static String firstName = "Mamatha";
	static String lastName = "varaprasad";
	static String phoneNumber = "9731779385";
	static String mailId = "mamathas2424@gmail.com";

	public static void main(String[] args) {

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://automationexercise.com/");

		// Home Page
		WebElement homePage = driver.findElement(By.xpath("//a[text() =' Home']"));
		System.out.println(homePage.isDisplayed()?"Home Page Visible":"Home Page Not visible");

		driver.findElement(By.xpath("//a[text()=' Signup / Login']")).click();

		WebElement actualUserTitle = driver.findElement(By.xpath("//h2[text()='New User Signup!']"));
		if (actualUserTitle.isDisplayed()) {

			System.out.println("New User signup visible");
		} else {
			System.out.println("New User signup not visible");
		}

		driver.findElement(By.xpath("//input[@placeholder='Name']")).sendKeys(firstName);
		driver.findElement(By.xpath("//input[@data-qa='signup-email']")).sendKeys(mailId);
		driver.findElement(By.xpath("//button[@data-qa='signup-button']")).click();

		// Account Information
		WebElement accountInformation = driver.findElement(By.xpath("//b[text()='Enter Account Information']"));
		if (accountInformation.isDisplayed()) {
			System.out.println("'ENTER ACCOUNT INFORMATION' is visible");
		} else {
			System.out.println("'ENTER ACCOUNT INFORMATION' is not visible");
		}

		driver.findElement(By.xpath("//input[@value='Mrs']")).click();
		driver.findElement(By.xpath("//input[@type='password']")).sendKeys("Mamatha@dream17");
		WebElement day = driver.findElement(By.xpath("//select[@id='days']"));
		Select sel = new Select(day);
		sel.selectByValue("17");
		WebElement month = driver.findElement(By.xpath("//select[@id='months']"));
		Select sel2 = new Select(month);
		sel2.selectByValue("10");
		WebElement year = driver.findElement(By.xpath("//select[@id='years']"));
		Select sel3 = new Select(year);
		sel3.selectByValue("1998");

		driver.findElement(By.xpath("//input[@id='newsletter']")).click();
		driver.findElement(By.xpath("//input[@id='optin']")).click();

		// Address information
		driver.findElement(By.xpath("//input[@id='first_name']")).sendKeys(firstName);
		driver.findElement(By.xpath("//input[@id='last_name']")).sendKeys(lastName);
		driver.findElement(By.xpath("//input[@id='company']")).sendKeys("Tek Pyramid");
		driver.findElement(By.xpath("//input[@id='address1']")).sendKeys("Chikkalsandra");
		driver.findElement(By.xpath("//input[@id='address2']")).sendKeys("Itmadu");
		driver.findElement(By.xpath("//select[@id='country']")).click();
		driver.findElement(By.xpath("//option[@value='India']")).click();
		driver.findElement(By.xpath("//input[@id='state']")).sendKeys("Karnataka");
		driver.findElement(By.xpath("//input[@id='city']")).sendKeys("Bangalore");
		driver.findElement(By.xpath("//input[@id='zipcode']")).sendKeys("560060");
		driver.findElement(By.xpath("//input[@id='mobile_number']")).sendKeys(phoneNumber);
		driver.findElement(By.xpath("//button[text()='Create Account']")).click();

		WebElement accountCreated = driver.findElement(By.xpath("//b[text()='Account Created!']"));
		if (accountCreated.isDisplayed()) {
			System.out.println("'ACCOUNT CREATED!' is visible");
		} else {
			System.out.println("'ACCOUNT CREATED!' is invisible");
		}
		driver.findElement(By.xpath("//a[text()='Continue']")).click();

		WebElement loggedIn = driver.findElement(By.xpath("//a[text()=' Logged in as ']"));
		if (loggedIn.isDisplayed()) {
			System.out.println("'Logged in as username' is visible");
		} else {
			System.out.println(" 'Logged in as username' is invisible");
		}

//		driver.findElement(By.xpath("//a[text()=' Delete Account']")).click();
//
//		WebElement accountDeleted = driver.findElement(By.xpath("//b[text()='Account Deleted!']"));
//		if (accountDeleted.isDisplayed()) {
//			System.out.println("'ACCOUNT DELETED!' is visible ");
//		} else {
//			System.out.println("'ACCOUNT DELETED!' is invisible");
//		}
//
//		driver.findElement(By.xpath("//a[text()='Continue']")).click();
	}
}
