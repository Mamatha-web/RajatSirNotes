package Section1;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class MakeMyTrip {

	public static void main(String[] args) throws InterruptedException {

		String month = "October 2026";
		String date = "17";

		ChromeOptions options = new ChromeOptions();
		options.addArguments("--disable-notifications");
		WebDriver driver = new ChromeDriver(options);
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(0));
		driver.get("https://www.goibibo.com/");
		driver.findElement(By.xpath("//span[@class='logSprite icClose']")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//span[text()='Departure']")).click();
		Thread.sleep(1000);

		while (true) {
			String actMonth = driver.findElement(By.xpath("//div[@class='DayPicker-Caption']")).getText();

			Thread.sleep(1000);
			System.out.println(actMonth);
			if (actMonth.equals(month)) {
				System.out.println(actMonth);
				break;
			}
			driver.findElement(By.xpath("//span[@aria-label='Next Month']")).click();
		}
		driver.findElement(By.xpath("//div[@class='dateInnerCell']/p[text()='" + date + "']")).click();

		driver.close();
	}

}
