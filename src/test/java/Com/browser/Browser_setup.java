package Com.browser;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Browser_setup {

	WebDriver driver = null;

    public WebDriver loadDriver(String browser, String weburl) {
    	if (browser.equals("Chrome")) {
			System.setProperty("webdriver.chrome.driver", "C:\\Users\\OTS 10\\Downloads\\chromedriver-win64\\edgedriver_win64\\chromedriver-win64\\chromedriver.exe");
			driver = new ChromeDriver();
			driver.manage().window().maximize();
		}
        
    	driver.get(weburl);
        return driver;
    }
	
	
	
	
}
