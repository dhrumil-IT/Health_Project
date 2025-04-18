package Com.Test;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import Com.browser.Browser_setup;
import Com.controller.Login_Page;
import Com.controller.MakeAppointment_Page;

public class Test_cases {

	WebDriver driver = null;
	Login_Page lp = null;
	MakeAppointment_Page mp = null;

	@BeforeTest
	public void befortest() throws InterruptedException {
		lp = new Login_Page();
		mp = new MakeAppointment_Page ();
		driver = new Browser_setup().loadDriver("Chrome",
				"https://katalon-demo-cura.herokuapp.com/index.php#appointment");
		driver.manage().window().maximize();
		Thread.sleep(2000);
	}

	@Test(priority = 1, description = "Login Page")

	public void test1() throws InterruptedException {
		
		lp.Appoitment_button(driver);
		lp.Username(driver, "John Doe");
		lp.Password(driver, "ThisIsNotAPassword");
		lp.Login_button(driver);
		

	}
	
	@Test (priority =2 , description = "Make Appoitment Page")
	
	public void test2() {
		
		mp.Facillity_dropdown(driver);
		mp.Apply_button_checkbox(driver);
		mp.Healthcare_program_radio_button(driver);
		mp.Visite_date(driver, "20/06/2025");
		mp.Comment(driver, "Test");
		mp.Book_Appointment_button(driver);
		mp.Appointment_Confirmation_Facility(driver);
		
	}

}
