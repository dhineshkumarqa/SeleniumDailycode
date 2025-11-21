package SeleniumPractice;

import java.time.Duration;

import org.jspecify.annotations.Nullable;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class Day1 {

	public static void main(String[] args) 
	{
	
		ChromeDriver driver = new ChromeDriver();
		driver.get("https://www.saucedemo.com/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		@Nullable
		String attribute = driver.findElement(By.id("user-name")).getAttribute("id");
		@Nullable
		String attribute2 = driver.findElement(By.id("password")).getAttribute("id");
		@Nullable
		String attribute3 = driver.findElement(By.id("login-button")).getAttribute("id");
		System.out.println(attribute);
		System.out.println(attribute2);
		System.out.println(attribute3);
		driver.close();

	}

}
