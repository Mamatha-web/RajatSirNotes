package Section1;

import org.openqa.selenium.By;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class DemoAppsTextField {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.get("https://demoapps.qspiders.com/ui?scenario=1");
		Thread.sleep(2000);
		List<WebElement> ele = driver.findElements(By.tagName("input"));
		Thread.sleep(2000);
		//System.out.println(ele.size());
		int count = 0;
		
		for(WebElement e : ele)
		{
			count++;
			
		}
		System.out.println(count);
		
		driver.close();
           
           
          
           
        
	}

}
