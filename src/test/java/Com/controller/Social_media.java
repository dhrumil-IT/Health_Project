package Com.controller;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class Social_media {

	public void Facebook(WebDriver driver) {

		try {
			driver.findElement(By.cssSelector(".fa.fa-facebook.fa-fw.fa-3x")).click();
			Thread.sleep(2000);
			System.out.println("Facebook click successfully!");
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			System.err.print("Facebook does not click successfully");

		}

	}

	public void Twitter(WebDriver driver) {

		try {
			driver.findElement(By.cssSelector(".fa.fa-twitter.fa-fw.fa-3x")).click();
			Thread.sleep(2000);
			System.out.println("Twitter click successfully!");
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			System.err.print("Twitter does not click successfully");

		}

	}

	public void Net(WebDriver driver) {

		try {
			driver.findElement(By.cssSelector(".fa.fa-dribbble.fa-fw.fa-3x")).click();
			Thread.sleep(2000);
			System.out.println("Net click successfully!");
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			System.err.print("Net does not click successfully");

		}

	}

}
