package Day2;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import org.testng.annotations.Test;



public class Register extends Baseclass
{
	@Test(dataProvider = "getdata")
	public void Registeruser(String passowrd, String firstname, String lastname,String Company, String address, String state, String city, String zipcode, String Phonenumber,String Name, String email)
	{
		
		String title = driver.getTitle();
		System.out.println(title);
		String actualtitle = "Automation Exercise";
		Assert.assertEquals(title,actualtitle, "the title is not matching" );
		driver.findElement(By.xpath("//div[@class='shop-menu pull-right']//a/i[@class='fa fa-lock']")).click();
		WebElement NewUser = driver.findElement(By.xpath("//h2[text()='New User Signup!']"));
		if(NewUser.isDisplayed())
		{
			System.out.println("New User value is Displayed");
		}
		else
		{
			System.out.println("New User value is Not displayed");
		}
		driver.findElement(By.name("name")).sendKeys(Name);
		driver.findElement(By.xpath("//h2[text()='New User Signup!']//following-sibling::form//input[3]")).sendKeys(email);
		driver.findElement(By.xpath("//button[text()='Signup']")).click();
		
		String AccInfo = driver.findElement(By.xpath("//b[text()='Enter Account Information']")).getText();
		System.out.println(AccInfo);
		Assert.assertEquals(AccInfo, "ENTER ACCOUNT INFORMATION", "Little is not matching");
		
		driver.findElement(By.name("title")).click();
		
		driver.findElement(By.id("password")).sendKeys(passowrd);
		
		WebElement element = driver.findElement(By.id("days"));
		
		Select select = new Select(element);
		
		select.selectByVisibleText("14");
		
		WebElement element1 = driver.findElement(By.id("months"));
		
		Select select1 = new Select(element1);
		
		select1.selectByValue("6");
		
		WebElement element2 = driver.findElement(By.id("years"));
		
		Select select2 = new Select(element2);
		
		select2.selectByIndex(22);
		
		driver.findElement(By.id("first_name")).sendKeys(firstname);
		
		driver.findElement(By.id("last_name")).sendKeys(lastname);
		
		driver.findElement(By.id("company")).sendKeys(Company);
		
		driver.findElement(By.id("address1")).sendKeys(address);
		
		WebElement country = driver.findElement(By.id("country"));
		
		Select sc = new Select(country);
		
		sc.selectByVisibleText("India");
		
		driver.findElement(By.id("state")).sendKeys(state);
		
		driver.findElement(By.id("city")).sendKeys(city);
		
		driver.findElement(By.id("zipcode")).sendKeys(zipcode);
		
		driver.findElement(By.id("mobile_number")).sendKeys(Phonenumber);
		
		driver.findElement(By.xpath("//button[text()='Create Account']")).click();
		
		String Accountcreated = driver.findElement(By.xpath("//b[text()='Account Created!']")).getText();
		
		if(Accountcreated.equalsIgnoreCase("Account Created!"))
		{
			System.out.println("Account Created is visible");
		}
		else
		{
			System.out.println("Account Created is not visible");
		}
		
		driver.findElement(By.xpath("//a[text()='Continue']")).click();
		
		driver.findElement(By.xpath("//ul[@class='nav navbar-nav']//li[5]")).click();
		
		String Accountdeleted = driver.findElement(By.xpath("//b[text()='Account Deleted!']")).getText();
		
		if(Accountdeleted.equalsIgnoreCase("Account Deleted!"))
		{
			System.out.println("Account deleted is visible");
		}
		else
		{
			System.out.println("Account deleted is not visible");
		}
		
		driver.findElement(By.xpath("//a[text()='Continue']")).click();
	}

}
