package Com.controller;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class Login_Page {

	public void Appoitment_button(WebDriver driver) {

		try {
			driver.findElement(By.xpath("//a[@id='btn-make-appointment']")).click();
			Thread.sleep(2000);
			System.out.println("Appoitment button succesfully click!");
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			System.err.print("Appoitment button does not succesfully click");
		}

	}

	public void Username(WebDriver driver, String value) {

		try {
			driver.findElement(By.xpath("//*[@id='txt-username']")).sendKeys(value);
			Thread.sleep(2000);
			System.out.println("Username enter succesfully!");
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			System.err.print("Username does not enter succesfully");
		}

	}
	
	public void Password (WebDriver driver, String value) {

		try {
			driver.findElement(By.xpath("//*[@id='txt-password']")).sendKeys(value);
			Thread.sleep(2000);
			System.out.println("Password enter succesfully!");
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			System.err.print("Password does not enter succesfully");
		}

	}
	public void Login_button (WebDriver driver) {

		try {
			driver.findElement(By.xpath("//*[@id='btn-login']")).click();
			Thread.sleep(2000);
			System.out.println("Login button click succesfully!");
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			System.err.print("Login button does not click succesfully");
		}

	}
}
