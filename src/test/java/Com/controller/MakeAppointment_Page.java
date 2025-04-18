package Com.controller;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

public class MakeAppointment_Page {

	public void Facillity_dropdown(WebDriver driver) {

		try {
			Select s1 = new Select(driver.findElement(By.id("combo_facility")));
			s1.selectByIndex(2);
			Thread.sleep(2000);
			System.out.println("Facillity dropdown is selected!");
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			System.err.print("Facillity dropdown is not selected!");
		}

	}

	public void Apply_button_checkbox(WebDriver driver) {

		try {
			driver.findElement(By.id("chk_hospotal_readmission")).click();
			Thread.sleep(2000);
			System.out.println("Apply checkbox is selected!");
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			System.err.print("Apply checkbox is not selected!");
		}

	}

	public void Healthcare_program_radio_button(WebDriver driver) {

		try {
			driver.findElement(By.id("radio_program_medicare")).click();
			Thread.sleep(2000);
			System.out.println("Healthcare program radio button is selected!");
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			System.err.print("Healthcare program radio button is not selected!");
		}

	}

	public void Visite_date(WebDriver driver, String value) {

		try {
			driver.findElement(By.id("txt_visit_date")).sendKeys(value);
			Thread.sleep(2000);
			System.out.println("Visit Date (Required) is selected!");
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			System.err.print("Visit Date (Required) is not selected!");
		}

	}

	public void Comment(WebDriver driver, String value) {

		try {
			driver.findElement(By.id("txt_comment")).sendKeys(value);
			Thread.sleep(2000);
			System.out.println("Comment is enter succesfully!");
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			System.err.print("Comment is not enter succesfully!");
		}

	}

	public void Book_Appointment_button(WebDriver driver) {

		try {
			driver.findElement(By.id("btn-book-appointment")).click();
			Thread.sleep(2000);
			System.out.println("Book Appointment button click succesfully!");
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			System.err.print("Book Appointment button is not click succesfully!");

		}

	}
	
	public void Appointment_Confirmation_Facility (WebDriver driver)
	{
		
		WebElement hospitalReadmission = driver.findElement(By.id("hospital_readmission"));
		System.out.println("Apply for hospital readmission: " + hospitalReadmission.getText());

		WebElement program = driver.findElement(By.id("program"));
		System.out.println("Healthcare Program: " + program.getText());

		WebElement visitDate = driver.findElement(By.id("visit_date"));
		System.out.println("Visit Date: " + visitDate.getText());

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
