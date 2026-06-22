package BasePackage;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.safari.SafariDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;

import io.github.bonigarcia.wdm.WebDriverManager;

/**
 * BaseClassTwo - Base Class for all Selenium Test Automation with fallback defaults
 * This class contains all WebDriver initialization and prerequisite configurations
 * Supports multiple browsers: Chrome, Firefox, and Safari
 * Handles setup (BeforeMethod) and teardown (AfterMethod) for each test
 * Uses default URL when properties file URL is not available
 */
public class BaseClassTwo {

	private static final String PROPERTIES_PATH = "src/main/java/DataPackage/getdata.properties";
	private static final String DEFAULT_BASE_URL = "https://opensource-demo.orangehrmlive.com/web/index.php/auth/login";

	// WebDriver instances
	protected WebDriver driver;
	protected WebDriverWait wait;
	protected Properties properties;
	protected String browserType;
	protected String baseUrl;

	// Browser types
	public static final String CHROME_BROWSER = "chrome";
	public static final String FIREFOX_BROWSER = "firefox";
	public static final String SAFARI_BROWSER = "safari";

	// Timeout constants (in seconds)
	protected static final int IMPLICIT_WAIT_TIMEOUT = 10;
	protected static final int EXPLICIT_WAIT_TIMEOUT = 15;
	protected static final int PAGE_LOAD_TIMEOUT = 30;

	public BaseClassTwo() {
		loadProperties();
	}

	/**
	 * Setup method - Runs before each test
	 * Initializes the WebDriver with the specified browser type
	 * Opens the browser and redirects to the base URL
	 * @param browserType - The browser to launch (chrome, firefox, safari)
	 */
	@BeforeMethod
	@Parameters("browserType")
	public void setUp(@Optional String browserType) {
		System.out.println("========== Starting Test Setup ==========");
		this.browserType = getBrowserValue(browserType);
		initializeDriver(this.browserType);
		System.out.println("========== Setup Completed ==========");
	}

	/**
	 * Teardown method - Runs after each test
	 * Closes the browser and cleans up resources
	 */
	@AfterMethod
	public void tearDown() {
		System.out.println("\n========== Starting Test Teardown ==========");
		closeBrowser();
		System.out.println("========== Teardown Completed ==========");
	}

	private void loadProperties() {
		properties = new Properties();
		try (InputStream input = new FileInputStream(PROPERTIES_PATH)) {
			properties.load(input);
			browserType = getProperty("browser", CHROME_BROWSER);
			baseUrl = getProperty("baseUrl", DEFAULT_BASE_URL);
			System.out.println("✓ Properties loaded successfully from " + PROPERTIES_PATH);
		} catch (IOException e) {
			browserType = CHROME_BROWSER;
			baseUrl = DEFAULT_BASE_URL;
			System.out.println("⚠ Unable to load getdata.properties, using defaults. Error: " + e.getMessage());
		}
	}

	private String getProperty(String key, String defaultValue) {
		String value = properties.getProperty(key, defaultValue);
		if (value == null) {
			return defaultValue;
		}
		return value.replace("\"", "").trim();
	}

	private String getBrowserValue(String browserType) {
		if (browserType == null || browserType.trim().isEmpty()) {
			return this.browserType != null ? this.browserType : CHROME_BROWSER;
		}
		return browserType.trim().toLowerCase();
	}

	/**
	 * Initialize WebDriver based on browser type
	 * @param browserType - The browser to launch (chrome, firefox, safari)
	 */
	public void initializeDriver(String browserType) {
		String selectedBrowser = browserType == null ? CHROME_BROWSER : browserType.toLowerCase();
		switch (selectedBrowser) {
			case CHROME_BROWSER:
				initializeChromeDriver();
				break;
			case FIREFOX_BROWSER:
				initializeFirefoxDriver();
				break;
			case SAFARI_BROWSER:
				initializeSafariDriver();
				break;
			default:
				System.out.println("Browser not supported. Defaulting to Chrome");
				initializeChromeDriver();
				selectedBrowser = CHROME_BROWSER;
		}

		setImplicitWait();
		setPageLoadTimeout();
		wait = new WebDriverWait(driver, Duration.ofSeconds(EXPLICIT_WAIT_TIMEOUT));
		maximizeWindow();

		navigateToBaseURL();
	}

	/**
	 * Initialize Chrome WebDriver
	 */
	private void initializeChromeDriver() {
		try {
			WebDriverManager.chromedriver().setup();
			driver = new ChromeDriver();
			System.out.println("✓ Chrome Driver initialized successfully");
		} catch (Exception e) {
			System.out.println("✗ Failed to initialize Chrome Driver: " + e.getMessage());
			throw e;
		}
	}

	/**
	 * Initialize Firefox WebDriver
	 */
	private void initializeFirefoxDriver() {
		try {
			WebDriverManager.firefoxdriver().setup();
			driver = new FirefoxDriver();
			System.out.println("✓ Firefox Driver initialized successfully");
		} catch (Exception e) {
			System.out.println("✗ Failed to initialize Firefox Driver: " + e.getMessage());
			throw e;
		}
	}

	/**
	 * Initialize Safari WebDriver
	 */
	private void initializeSafariDriver() {
		try {
			driver = new SafariDriver();
			System.out.println("✓ Safari Driver initialized successfully");
		} catch (Exception e) {
			System.out.println("✗ Failed to initialize Safari Driver: " + e.getMessage());
			System.out.println("Note: Safari WebDriver requires Safari 15+ on macOS");
			throw e;
		}
	}

	/**
	 * Set implicit wait for all elements
	 */
	private void setImplicitWait() {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(IMPLICIT_WAIT_TIMEOUT));
		System.out.println("⏱ Implicit wait set to " + IMPLICIT_WAIT_TIMEOUT + " seconds");
	}

	/**
	 * Set page load timeout
	 */
	private void setPageLoadTimeout() {
		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(PAGE_LOAD_TIMEOUT));
		System.out.println("⏱ Page load timeout set to " + PAGE_LOAD_TIMEOUT + " seconds");
	}

	/**
	 * Navigate to the base URL
	 */
	public void navigateToBaseURL() {
		driver.navigate().to(baseUrl);
		System.out.println("→ Navigated to: " + baseUrl);
	}

	/**
	 * Maximize the browser window
	 */
	public void maximizeWindow() {
		driver.manage().window().maximize();
		System.out.println("↔ Browser window maximized");
	}

	/**
	 * Get the current WebDriver instance
	 * @return WebDriver instance
	 */
	public WebDriver getDriver() {
		return driver;
	}

	/**
	 * Get the WebDriverWait instance
	 * @return WebDriverWait instance
	 */
	public WebDriverWait getWait() {
		return wait;
	}

	public String getBaseUrl() {
		return baseUrl;
	}

	public Properties getProperties() {
		return properties;
	}

	/**
	 * Close the browser and quit the WebDriver session
	 */
	public void closeBrowser() {
		if (driver != null) {
			try {
				driver.quit();
				System.out.println("✓ Browser closed successfully");
			} catch (Exception e) {
				System.out.println("✗ Error closing browser: " + e.getMessage());
			}
		}
	}

	/**
	 * Refresh the current page
	 */
	public void refreshPage() {
		driver.navigate().refresh();
		System.out.println("↻ Page refreshed");
	}

	/**
	 * Navigate back in browser history
	 */
	public void navigateBack() {
		driver.navigate().back();
		System.out.println("← Navigated back");
	}

	/**
	 * Navigate forward in browser history
	 */
	public void navigateForward() {
		driver.navigate().forward();
		System.out.println("→ Navigated forward");
	}

	/**
	 * Get page title
	 * @return String - Page title
	 */
	public String getPageTitle() {
		return driver.getTitle();
	}

	/**
	 * Get current page URL
	 * @return String - Current URL
	 */
	public String getCurrentURL() {
		return driver.getCurrentUrl();
	}

	/**
	 * Wait for a specific duration (in milliseconds)
	 * @param millis - Duration to wait in milliseconds
	 */
	public void waitForDuration(long millis) {
		try {
			Thread.sleep(millis);
		} catch (InterruptedException e) {
			System.out.println("✗ Wait interrupted: " + e.getMessage());
			e.printStackTrace();
		}
	}

	/**
	 * Delete all browser cookies
	 */
	public void deleteAllCookies() {
		driver.manage().deleteAllCookies();
		System.out.println("🗑 All cookies deleted");
	}

	/**
	 * Get driver name/type
	 * @return String - Driver type (ChromeDriver, FirefoxDriver, SafariDriver)
	 */
	public String getDriverName() {
		return driver.getClass().getSimpleName();
	}

	/**
	 * Get browser type name
	 * @return String - Browser type name
	 */
	public String getBrowserName() {
		if (driver instanceof RemoteWebDriver) {
			String browserName = ((RemoteWebDriver) driver).getCapabilities().getBrowserName();
			return browserName != null ? browserName : "Unknown";
		}
		return driver != null ? driver.getClass().getSimpleName() : "Unknown";
	}
}
