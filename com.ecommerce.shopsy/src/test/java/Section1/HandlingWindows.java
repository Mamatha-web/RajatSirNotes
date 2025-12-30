package Section1;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Calendar;
import java.util.Date;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.google.common.io.Files;

public class HandlingWindows {

	public static void main(String[] args) throws IOException {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2000));
		driver.get("https://demoapps.qspiders.com/ui?scenario=1");
		
		driver.findElement(By.xpath("//section[text()='Popups']")).click();
		driver.findElement(By.xpath("//section[text()='Browser Windows']")).click();
		
		driver.findElement(By.xpath("//h2[text()='Laptop']/following-sibling::button")).click();
		
		String parentId = driver.getWindowHandle();
		Set<String> allIds = driver.getWindowHandles();
		
		for( String id : allIds) {
			
			if(!id.equals(parentId)) {
				driver.switchTo().window(id);
			}
		}
		
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(15));
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//button[text()='Add to Cart']")));
		
		driver.findElement(By.xpath("//button[text()='Add to Cart']")).click();
		String price = driver.findElement(By.xpath("//p[@class='text-gray-800 font-semibold text-lg mb-3']")).getText();
		System.out.println("price of Laptop is " + price);
		
		Calendar cal = Calendar.getInstance();
		Date d = cal.getTime();
		SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-YYYY hh-mm-ss");
		String dateTimeStamp = sdf.format(d);
		
		TakesScreenshot ts = (TakesScreenshot) driver;
		File src = ts.getScreenshotAs(OutputType.FILE);
		File dest = new File ("C:\\Users\\Mamat\\eclipse-workspace\\com.ecommerce.shopsy\\src\\test\\java\\Screeshot\\handlingWindows"+dateTimeStamp+".png");
		Files.copy(src, dest);
	}

}
