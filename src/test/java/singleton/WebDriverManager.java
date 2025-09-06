package singleton;

import org.openqa.selenium.WebDriver;

public class WebDriverManager {
	
	private static volatile WebDriverManager instance;
	private static ThreadLocal<WebDriver> tlDriver = new ThreadLocal<WebDriver>();
	
	private WebDriverManager() {
		
	}
	
	private void initDriver(String browser) {
		switch (browser) {
		case "chrome":
			tlDriver.set(io.github.bonigarcia.wdm.WebDriverManager.chromedriver().create());
			break;
		case "firefox":
			tlDriver.set(io.github.bonigarcia.wdm.WebDriverManager.firefoxdriver().create());
			break;
		case "edge":
			tlDriver.set(io.github.bonigarcia.wdm.WebDriverManager.edgedriver().create());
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
