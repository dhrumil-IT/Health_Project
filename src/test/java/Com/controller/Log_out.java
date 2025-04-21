package Com.controller;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class Log_out {

	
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
	public void Logout_button(WebDriver driver) {

		try {
			driver.findElement(By.xpath("//a[text()='Logout']")).click();
			Thread.sleep(2000);
			System.out.println("Logout button click successfully!");
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			System.err.print("Logout button does not click successfully");
		}

	}
	
	
}
