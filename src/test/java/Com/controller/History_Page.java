package Com.controller;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class History_Page {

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

	public void Histoy_option(WebDriver driver) {

		try {
			driver.findElement(By.xpath("//a[text()='History']")).click();
			Thread.sleep(2000);
			System.out.println("History option click successfully!");
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			System.err.print("History option does not click successfully");
		}

	}

	public void Appointment_Confirmation_Facility(WebDriver driver) {

		WebElement hospitalReadmission = driver.findElement(By.id("hospital_readmission"));
		System.out.println("Apply for hospital readmission: " + hospitalReadmission.getText());

		WebElement program = driver.findElement(By.id("program"));
		System.out.println("Healthcare Program: " + program.getText());

		WebElement comment = driver.findElement(By.id("comment"));
		System.out.println("Comment: " + comment.getText());

	}
	public void Go_to_Homepage_button(WebDriver driver) {

		try {
			driver.findElement(By.xpath("//a[normalize-space()='Go to Homepage']")).click();
			Thread.sleep(2000);
			System.out.println("Go to Homepage button click succesfully!");
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			System.err.print("Go to Homepage button is not click succesfully!");

		}

	}

}
