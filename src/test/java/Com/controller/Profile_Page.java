package Com.controller;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class Profile_Page {
//note:- Profile Page does not made , under construction
	public void Hamburg_icon(WebDriver driver) {

		try {
			driver.findElement(By.id("menu-toggle")).click();
			Thread.sleep(2000);
			System.out.println("Hamburg icon click successfully!");
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			System.err.print("Hamburg icon does not click successfully");

		}

	}
	public void Profile_option(WebDriver driver) {

		try {
			driver.findElement(By.xpath("//a[text()='Profile']")).click();
			Thread.sleep(2000);
			System.out.println("Profile option click successfully!");
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			System.err.print("Profile option does not click successfully");
			driver.navigate().back();
		}

	}

}
