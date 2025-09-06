package singleton;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;

public class WebDriverManager {
	
	private static volatile WebDriverManager instance;
	private static ThreadLocal<WebDriver> tlDriver = new ThreadLocal<WebDriver>();
	
	private WebDriverManager() {
		
	}
	
	private void initDriver(String browser) {
		switch (browser) {
		case "chrome":
			io.github.bonigarcia.wdm.WebDriverManager.chromedriver().setup();
			ChromeOptions options = new ChromeOptions();
			options.addArguments("--headless");
			options.addArguments("--no-sandbox");
			options.addArguments("--disable-dev-shm-usage");
			tlDriver.set(new ChromeDriver(options));
			break;
		case "firefox":
			tlDriver.set(io.github.bonigarcia.wdm.WebDriverManager.firefoxdriver().create());
			break;
		case "edge":
			io.github.bonigarcia.wdm.WebDriverManager.edgedriver().setup();
			EdgeOptions edgeOptions = new EdgeOptions();
			edgeOptions.addArguments("--headless");
			edgeOptions.addArguments("--no-sandbox");
			edgeOptions.addArguments("--disable-dev-shm-usage");
			tlDriver.set(new EdgeDriver(edgeOptions));
			
			break;

		default:
			throw new IllegalArgumentException("Invalid browser "+browser);
		}
	}
	public static WebDriverManager getInstance(String browser) {
		
		if (instance ==  null) {
			synchronized (WebDriverManager.class) {
				if (instance == null) {
					instance = new WebDriverManager();
				}
			}
			
		}
		
		if (tlDriver.get() == null) {
			instance.initDriver(browser);
		}
		return instance;
		
	}
	
	public WebDriver getDriver() {
		return tlDriver.get();
	}
	
	public static void quitBrowser() {
		if (tlDriver.get() != null) {
			tlDriver.get().quit();
			tlDriver.remove();
			
		}
	}
	
	

}
