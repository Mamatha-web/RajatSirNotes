package Section1;
import org.openqa.selenium.chrome.ChromeDriver;

public class BasicValidationMethods {

	public static void main(String[] args) {
		ChromeDriver driver = new ChromeDriver();
		driver.get("https://www.instagram.com/");
		driver.manage().window().maximize();
		driver.navigate().to("https://www.facebook.com/");
		
		
		String expectedUrl = "https://www.facebook.com/";
		String expectedTitle = "Facebook – log in or sign up";
		
		String actualUrl = driver.getCurrentUrl();
		String actualTitle = driver.getTitle();
		
		if(actualUrl.equals(expectedUrl)){
			System.out.println("Login page is Displayed");
		}
		else {
			System.out.println("Login page not displayed");
		}
		
		if(actualTitle.equals(expectedTitle)) {
			System.out.println("title displayed");
		}
		else
			System.out.println("title not displayed");
		driver.close();
		

	}

}
