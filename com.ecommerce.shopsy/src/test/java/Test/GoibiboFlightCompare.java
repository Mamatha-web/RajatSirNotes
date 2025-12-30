package Test;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class GoibiboFlightCompare {

	static WebDriver driver;

	public static void main(String[] args) {

		driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.manage().window().maximize();
		driver.get("https://www.goibibo.com/");
		driver.findElement(By.className("logSprite icClose")).click();
		driver.findElement(By.className("primaryBtn font24 latoBold widgetSearchBtn ")).click();
		List<WebElement> regularFlights = driver.findElements(By.xpath("//p[@class='boldFont blackText airlineName']"));
		for(WebElement flight : regularFlights)
		{
			System.out.println(flight.getText());
		}

	}

}
