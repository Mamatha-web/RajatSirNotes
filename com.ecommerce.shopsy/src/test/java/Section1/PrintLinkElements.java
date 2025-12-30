package Section1;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class PrintLinkElements {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.facebook.com/");
		List<WebElement> ele = driver.findElements(By.tagName("a"));
		for(WebElement e : ele)
		System.out.println(e.getText());
		driver.close();
           
           
           
           
        
	}

}
