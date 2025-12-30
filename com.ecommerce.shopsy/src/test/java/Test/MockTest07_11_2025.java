package Test;

import java.io.File;
import java.time.Duration;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Action;
import org.openqa.selenium.interactions.Actions;

import com.google.common.io.Files;

public class MockTest07_11_2025 {
	//======================Amazon============================

	public static void main(String[] args) throws InterruptedException, Exception {

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(0));
		driver.get("https://www.amazon.in/");
		String title = "Titan";

		// -------search
		driver.findElement(By.id("twotabsearchtextbox")).sendKeys(title);
		Thread.sleep(2000);
		driver.findElement(By.xpath("(//div[@class='s-suggestion s-suggestion-ellipsis-direction'])[3]")).click();

		// -------select checkbox
		Actions act = new Actions(driver);
		WebElement colour = driver.findElement(By.xpath("//span[text()='Band Colour']")); 
		
		act.scrollToElement(colour).perform();
		Thread.sleep(2000);
		driver.findElement(By.xpath("(//div[@class='a-checkbox a-checkbox-fancy s-navigation-checkbox aok-float-left'])[2]")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("(//div[@class='a-checkbox a-checkbox-fancy s-navigation-checkbox aok-float-left'])[3]")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("(//div[@class='a-checkbox a-checkbox-fancy s-navigation-checkbox aok-float-left'])[4]")).click();
		Thread.sleep(2000);
		
		// ------click on product
		driver.findElement(By.xpath("//img[@class='s-image']")).click();

		// -------Screenshot of the page
		TakesScreenshot ts = (TakesScreenshot) driver;
		File dest = ts.getScreenshotAs(OutputType.FILE);
		File scr = new File(
				"C:\\Users\\Mamat\\eclipse-workspace\\com.ecommerce.shopsy\\src\\test\\java\\Screeshot\\img.png");
		Files.copy(dest, scr);

		// ----switching window 

		String parentid = driver.getWindowHandle();
		Set<String> allIds = driver.getWindowHandles();
		for (String id : allIds) {
			if (!id.equals(parentid)) {
				driver.switchTo().window(id);
			}
		}

		// -----------printing details
		Thread.sleep(2000);
		//WebElement ele = driver.findElement(By.xpath("(//div[@class='a-section'])[8]"));
		//System.out.println(ele.getText());


		//-------printing side by side
		
		List<WebElement> key = driver.findElements(By.xpath("//span[@style='font-weight: 600;']"));
		List<WebElement> value = driver.findElements(By.xpath("//span[@style='font-weight: 400;']"));

		for (int i = 0; i <= key.size()-1; i++) {
			Thread.sleep(1000);
			String k = key.get(i).getText();
			String v = value.get(i).getText();
			System.out.println(k + "  :  " + v);
		}
		

	/*List<WebElement> key = driver.findElements(By.xpath("//th[@class='a-color-secondary a-size-base prodDetSectionEntry']"));

		for (WebElement k : key) {
			List<WebElement> value = driver.findElements(By.xpath("//td[@class='a-size-base prodDetAttrValue']"));
			for (WebElement v : value) {
				{
					System.out.println(k.getText() + "  :  " + v.getText());
				}

			}
		}*/
	}

}
