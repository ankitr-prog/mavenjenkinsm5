package Organisation;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class createOrg {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("http://localhost:8888/");
		WebElement userField= driver.findElement(By.name("user_name"));
		WebElement passField= driver.findElement(By.name("user_password"));
		
		userField.sendKeys("admin");
		passField.sendKeys("manager" + Keys.ENTER);
		
		Thread.sleep(3000);
		driver.quit();
	}

}
