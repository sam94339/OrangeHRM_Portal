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
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;

import Pages.DashBoard;
import Pages.LoginPage;
import io.github.bonigarcia.wdm.WebDriverManager;

/**
 * BaseClass - Base Class for all Selenium Test Automation
 * This class contains all WebDriver initialization and prerequisite configurations
 * Supports multiple browsers: Chrome, Firefox, and Safari
 * Handles setup (BeforeMethod) and teardown (AfterMethod) for each test
 */
public class BaseClass {

	private static final String PROPERTIES_PATH = "src/main/java/DataPackage/getdata.properties";
	private static final ThreadLocal<WebDriver> DRIVER_THREAD_LOCAL = new ThreadLocal<WebDriver>();
	private static final ThreadLocal<WebDriverWait> WAIT_THREAD_LOCAL = new ThreadLocal<WebDriverWait>();
	private static final ThreadLocal<LoginPage> LOGIN_PAGE_THREAD_LOCAL = new ThreadLocal<LoginPage>();
	private static final ThreadLocal<DashBoard> DASHBOARD_THREAD_LOCAL = new ThreadLocal<DashBoard>();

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
	
	//Login page object
	protected LoginPage loginPage;
	
	//Login page credentials
	protected static final String VALID_USERNAME = "Admin";
	protected static final String VALID_PASSWORD = "admin123";
	
	//Dashboard page object
	protected DashBoard dashboard;

	public BaseClass() {
		loadProperties();
	}

	/**
	 * Setup method - Runs before each test
	 * Initializes the WebDriver with the specified browser type
	 * Opens the browser and redirects to the base URL
	 * @param browserType - The browser to launch (chrome, firefox, safari)
	 */
	@BeforeMethod(alwaysRun = true)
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
	@AfterMethod(alwaysRun = true)
	public void tearDown() {
		System.out.println("\n========== Starting Test Teardown ==========");
		closeBrowser();
		removeThreadLocalValues();
		System.out.println("========== Teardown Completed ==========");
	}

	private void loadProperties() {
		properties = new Properties();
		try (InputStream input = new FileInputStream(PROPERTIES_PATH)) {
			properties.load(input);
			browserType = getRequiredProperty("browser");
			baseUrl = getRequiredProperty("baseUrl");
		} catch (IOException e) {
			throw new RuntimeException("Unable to load getdata.properties from " + PROPERTIES_PATH, e);
		}
	}

	private String getRequiredProperty(String key) {
		String value = properties.getProperty(key);
		if (value == null || value.trim().isEmpty()) {
			throw new IllegalStateException("Required property '" + key + "' is missing or empty in " + PROPERTIES_PATH);
		}
		return value.replace("\"", "").trim();
	}

	private String getPropertyValue(String key, String defaultValue) {
		String value = properties.getProperty(key);
		if (value == null || value.trim().isEmpty()) {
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
		setWait(new WebDriverWait(getDriver(), Duration.ofSeconds(EXPLICIT_WAIT_TIMEOUT)));
		maximizeWindow();

		navigateToBaseURL();
	}

	/**
	 * Initialize Chrome WebDriver
	 */
	private void initializeChromeDriver() {
		try {
			setupChromeDriverManager();
			setDriver(new ChromeDriver());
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
			setupFirefoxDriverManager();
			setDriver(new FirefoxDriver());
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
			setDriver(new SafariDriver());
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
		getDriver().manage().timeouts().implicitlyWait(Duration.ofSeconds(IMPLICIT_WAIT_TIMEOUT));
		System.out.println("⏱ Implicit wait set to " + IMPLICIT_WAIT_TIMEOUT + " seconds");
	}

	/**
	 * Set page load timeout
	 */
	private void setPageLoadTimeout() {
		getDriver().manage().timeouts().pageLoadTimeout(Duration.ofSeconds(PAGE_LOAD_TIMEOUT));
		System.out.println("⏱ Page load timeout set to " + PAGE_LOAD_TIMEOUT + " seconds");
	}

	/**
	 * Navigate to the base URL
	 */
	public void navigateToBaseURL() {
		getDriver().navigate().to(baseUrl);
		System.out.println("→ Navigated to: " + baseUrl);
	}

	/**
	 * Maximize the browser window
	 */
	public void maximizeWindow() {
		getDriver().manage().window().maximize();
		System.out.println("↔ Browser window maximized");
	}

	/**
	 * Get the current WebDriver instance
	 * @return WebDriver instance
	 */
	public WebDriver getDriver() {
		return DRIVER_THREAD_LOCAL.get();
	}

	/**
	 * Get the WebDriverWait instance
	 * @return WebDriverWait instance
	 */
	public WebDriverWait getWait() {
		return WAIT_THREAD_LOCAL.get();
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
		WebDriver threadDriver = getDriver();
		if (threadDriver != null) {
			try {
				threadDriver.quit();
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
		getDriver().navigate().refresh();
		System.out.println("↻ Page refreshed");
	}

	/**
	 * Navigate back in browser history
	 */
	public void navigateBack() {
		getDriver().navigate().back();
		System.out.println("← Navigated back");
	}

	/**
	 * Navigate forward in browser history
	 */
	public void navigateForward() {
		getDriver().navigate().forward();
		System.out.println("→ Navigated forward");
	}

	/**
	 * Get page title
	 * @return String - Page title
	 */
	public String getPageTitle() {
		return getDriver().getTitle();
	}

	/**
	 * Get current page URL
	 * @return String - Current URL
	 */
	public String getCurrentURL() {
		return getDriver().getCurrentUrl();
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
		getDriver().manage().deleteAllCookies();
		System.out.println("🗑 All cookies deleted");
	}

	/**
	 * Get driver name/type
	 * @return String - Driver type (ChromeDriver, FirefoxDriver, SafariDriver)
	 */
	public String getDriverName() {
		return getDriver().getClass().getSimpleName();
	}

	/**
	 * Get browser type name
	 * @return String - Browser type name
	 */
	public String getBrowserName() {
		WebDriver threadDriver = getDriver();
		if (threadDriver instanceof RemoteWebDriver) {
			String browserName = ((RemoteWebDriver) threadDriver).getCapabilities().getBrowserName();
			return browserName != null ? browserName : "Unknown";
		}
		return threadDriver != null ? threadDriver.getClass().getSimpleName() : "Unknown";
	}
	
	public void validlogin() {
		
		setLoginPage(new LoginPage(getDriver()));
		String username = getPropertyValue("username", VALID_USERNAME);
		String password = getPropertyValue("password", getPropertyValue("pasword", VALID_PASSWORD));
		setDashboard(getLoginPage().login(username, password));
		getWait().until(ExpectedConditions.urlContains("dashboard"));
	}

	protected LoginPage getLoginPage() {
		return LOGIN_PAGE_THREAD_LOCAL.get();
	}

	protected DashBoard getDashboard() {
		return DASHBOARD_THREAD_LOCAL.get();
	}

	private void setDriver(WebDriver driver) {
		DRIVER_THREAD_LOCAL.set(driver);
		this.driver = driver;
	}

	private void setWait(WebDriverWait wait) {
		WAIT_THREAD_LOCAL.set(wait);
		this.wait = wait;
	}

	private void setLoginPage(LoginPage loginPage) {
		LOGIN_PAGE_THREAD_LOCAL.set(loginPage);
		this.loginPage = loginPage;
	}

	private void setDashboard(DashBoard dashboard) {
		DASHBOARD_THREAD_LOCAL.set(dashboard);
		this.dashboard = dashboard;
	}

	private void removeThreadLocalValues() {
		DRIVER_THREAD_LOCAL.remove();
		WAIT_THREAD_LOCAL.remove();
		LOGIN_PAGE_THREAD_LOCAL.remove();
		DASHBOARD_THREAD_LOCAL.remove();
		driver = null;
		wait = null;
		loginPage = null;
		dashboard = null;
	}

	private static synchronized void setupChromeDriverManager() {
		WebDriverManager.chromedriver().setup();
	}

	private static synchronized void setupFirefoxDriverManager() {
		WebDriverManager.firefoxdriver().setup();
	}
}
