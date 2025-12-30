package Section1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class MythraProductValidate {

	public static void main(String[] args) throws InterruptedException {
		
		String expectedTitle = "Red Gown";
		
		WebDriver driver = new ChromeDriver();
		Thread.sleep(2000);
		driver.manage().window().maximize();
		Thread.sleep(2000);
		driver.get("https://www.myntra.com/");
		Thread.sleep(2000);
	    WebElement searchBar = driver.findElement(By.className("desktop-searchBar"));
	    Thread.sleep(2000);
	    searchBar.sendKeys("Red Gown");
	    Thread.sleep(2000);
	    driver.findElement(By.className("desktop-submit")).click();
	    Thread.sleep(2000);
	    
	    String actualTitle = driver.getTitle();
	    if(actualTitle.contains(expectedTitle))
	    	System.out.println("product displayed");
	    else
	    	System.out.println("page not displayed");
	    String actualTitle2 = driver.getTitle();
	    System.out.println(actualTitle2);
	    driver.close();

	}

}
