package Com.Test;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import Com.browser.Browser_setup;
import Com.controller.Email_address;
import Com.controller.History_Page;
import Com.controller.Log_out;
import Com.controller.Login_Page;
import Com.controller.MakeAppointment_Page;
import Com.controller.Profile_Page;
import Com.controller.Social_media;

public class Test_cases {

	WebDriver driver = null;
	Login_Page lp = null;
	MakeAppointment_Page mp = null;
	History_Page hp = null;
	Profile_Page pp = null;
	Email_address ea = null;
	Social_media sm = null;
	Log_out lo = null;

	@BeforeTest
	public void befortest() throws InterruptedException {
		lp = new Login_Page();
		mp = new MakeAppointment_Page();
		hp = new History_Page();
		pp = new Profile_Page();
		ea = new Email_address();
        sm=  new Social_media ();
        lo = new Log_out();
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

	@Test(priority = 2, description = "Make Appoitment Page")

	public void test2() {

		mp.Facillity_dropdown(driver);
		mp.Apply_button_checkbox(driver);
		mp.Healthcare_program_radio_button(driver);
		mp.Visite_date(driver, "20/06/2025");
		mp.Comment(driver, "Test");
		mp.Book_Appointment_button(driver);
		mp.Appointment_Confirmation_Facility(driver);
		mp.Go_to_Homepage_button(driver);

	}

	@Test(priority = 3, description = "History Page")

	public void test3() {

		hp.Hamburg_icon(driver);
		hp.Histoy_option(driver);
		hp.Appointment_Confirmation_Facility(driver);
		hp.Go_to_Homepage_button(driver);
	}
	
	
	@Test(priority = 4, description = "Profile Page")

	public void test4() {
		
		pp.Hamburg_icon(driver);
		pp.Profile_option(driver);
	}

	//@Test(priority = 7, description = "Email address")

//	public void test7() {
		
		//ea.Email_address(driver);
	//}
	@Test(priority = 5, description = "Social Media")

	public void test5() {
		
		sm.Facebook(driver);
		sm.Twitter(driver);
		sm.Net(driver);
		
	}
	@Test(priority = 6, description = "Email address")

	public void test6() {
		lo.Logout_button(driver);
	}

	@AfterTest
	public void aftertest() {
		driver.manage().deleteAllCookies();
		driver.close();
	}
}
