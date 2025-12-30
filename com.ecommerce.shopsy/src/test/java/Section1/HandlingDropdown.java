package Section1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class HandlingDropdown {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		Thread.sleep(2000);
		
		driver.get("https://demoapps.qspiders.com/ui?scenario=1");
		Thread.sleep(2000);
        driver.findElement(By.xpath("//section[text()='Dropdown']")).click();
        Thread.sleep(2000);
        driver.findElement(By.xpath("//a[text()='Multi Select']")).click();
        Thread.sleep(2000);
        
        WebElement multi = driver.findElement(By.xpath("//select[@id='select-multiple-native']"));
        Select sel = new Select(multi);
        System.out.println(sel.isMultiple()?"multiple select":"single select");
        sel.selectByVisibleText("Mens Cotton Jacket...");
        sel.selectByVisibleText("Solid Gold Petite Mi...");
        sel.selectByVisibleText("Opna Women's Short S...");
        
        driver.findElement(By.xpath("//button[text()='Add']")).click();
        
	}

}
