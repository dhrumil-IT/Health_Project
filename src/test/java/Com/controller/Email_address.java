package Com.controller;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class Email_address {

	public void Email_address (WebDriver driver) {

		try {
			driver.findElement(By.linkText("info@katalon.com")).click();
			Thread.sleep(2000);
			System.out.println("Email address click successfully!");
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			System.err.print("Email address does not click successfully");
			driver.navigate().back();
		}

	}
	
	
	
	
}
