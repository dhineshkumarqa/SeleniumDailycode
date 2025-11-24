package Day2;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;

public class Baseclass
{
  public WebDriver driver;
  
    @BeforeMethod
	public void precondition()
	{
		driver = new ChromeDriver();
		driver.get("https://automationexercise.com/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	}
	
    @AfterMethod
	public void postCondition()
	{
		//driver.close();
	}
    
    @DataProvider()
    public String[][] getdata() throws IOException
    {
    	DataStorage sd = new DataStorage();
    	return sd.setdata();
    }
}
