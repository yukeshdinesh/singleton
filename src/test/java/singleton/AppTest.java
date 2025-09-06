package singleton;

import org.testng.annotations.Test;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;
import java.time.Duration;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterClass;


public class AppTest {
	
	private WebDriver driver;
	
	@BeforeClass
	@Parameters("browser")
	public void setup(String browser) {
		this.driver = WebDriverManager.getInstance(browser).getDriver();
		
	}
	
	@Test
	public void testGoogle() {
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	driver.get("https://www.google.com/?zx=1757009243936&no_sw_cr=1");
	System.out.println("The title of the page "+driver.getTitle());
	}
	
	
	@AfterClass
	public void tearDown() {
		WebDriverManager.quitBrowser();
	}

}
