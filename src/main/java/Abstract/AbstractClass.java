package Abstract;


import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;


/**
 * AbstractClass - Contains all common locators used throughout the OrangeHRM project
 * These locators are for elements available after successful login
 * Uses Page Object Model (POM) with @FindBy annotations
 * Automatically initializes PageFactory elements
 */
public class AbstractClass {

	protected WebDriver driver;
	protected WebDriverWait wait;

	/**
	 * Constructor to initialize WebDriver and PageFactory elements
	 * @param driver - WebDriver instance from test class
	 */
	public AbstractClass(WebDriver driver) {
		this.driver = driver;
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		PageFactory.initElements(driver, this);
	}

	// ==================== USER PROFILE & HEADER LOCATORS ====================
	
	/**
	 * User profile icon/button in top-right corner of the dashboard
	 */
	@FindBy(xpath = "//img[@alt='profile picture']")
	public WebElement userProfileIcon;
	
	/**
	 * User profile dropdown menu container
	 */
	@FindBy(xpath = "//div[@class='oxd-userdropdown']")
	public WebElement userProfileDropdown;
	
	// ==================== PROFILE MENU OPTIONS ====================
	
	/**
	 * About option in profile menu
	 */
	@FindBy(xpath = "//a[contains(text(), 'About')]")
	public WebElement profileAbout;
	
	/**
	 * Support option in profile menu
	 */
	@FindBy(xpath = "//a[contains(text(), 'Support')]")
	public WebElement profileSupport;
	
	/**
	 * Change Password option in profile menu
	 */
	@FindBy(xpath = "//a[contains(text(), 'Change Password')]")
	public WebElement profileChangePassword;
	
	/**
	 * Logout option in profile menu
	 */
	@FindBy(xpath = "//a[contains(text(), 'Logout')]")
	public WebElement profileLogout;
	
	// ==================== MAIN MENU/NAVIGATION LOCATORS ====================
	
	/**
	 * Dashboard menu item in left sidebar
	 */
	@FindBy(xpath = "//a[@href='/web/index.php/dashboard/index' or contains(@href, 'dashboard')]")
	public WebElement menuDashboard;
	
	/**
	 * PIM (Personnel Information Management) menu item
	 */
	@FindBy(xpath = "//a[@href='/web/index.php/pim/viewPimModule' or contains(@href, 'pim')]")
	public WebElement menuPIM;
	
	/**
	 * Leave menu item
	 */
	@FindBy(xpath = "//a[@href='/web/index.php/leave/viewLeaveModule' or contains(@href, 'leave')]")
	public WebElement menuLeave;
	
	/**
	 * Time menu item (Timesheet)
	 */
	@FindBy(xpath = "//a[@href='/web/index.php/time/viewTimeModule' or contains(@href, 'time')]")
	public WebElement menuTime;
	
	/**
	 * Recruitment menu item
	 */
	@FindBy(xpath = "//a[@href='/web/index.php/recruit/viewRecruitmentModule' or contains(@href, 'recruit')]")
	public WebElement menuRecruitment;
	
	/**
	 * My Info menu item (User's own information)
	 */
	@FindBy(xpath = "//a[@href='/web/index.php/pim/viewPersonalDetails' or contains(@href, 'myinfo')]")
	public WebElement menuMyInfo;
	
	/**
	 * Performance menu item
	 */
	@FindBy(xpath = "//a[@href='/web/index.php/performance/viewPerformanceModule' or contains(@href, 'performance')]")
	public WebElement menuPerformance;
	
	/**
	 * Administration menu item
	 */
	@FindBy(xpath = "//a[@href='/web/index.php/admin/viewAdminModule' or contains(@href, 'admin')]")
	public WebElement menuAdmin;
	
	/**
	 * Buzz menu item (Social feed/communication)
	 */
	@FindBy(xpath = "//a[@href='/web/index.php/buzz/viewBuzz' or contains(@href, 'buzz')]")
	public WebElement menuBuzz;
	
	// ==================== TOP HEADER ELEMENTS ====================
	
	/**
	 * Search box in header (if available)
	 */
	@FindBy(xpath = "//input[@placeholder='Search' or @placeholder='search']")
	public WebElement headerSearchBox;
	
	/**
	 * Notifications icon in header
	 */
	@FindBy(xpath = "//i[@class='bi bi-bell' or contains(@class, 'notification')]")
	public WebElement headerNotifications;
	
	/**
	 * Help icon in header
	 */
	@FindBy(xpath = "//a[@title='Help' or contains(@class, 'help')]")
	public WebElement headerHelp;
	
	// ==================== PAGE-SPECIFIC ELEMENTS ====================
	
	/**
	 * Page heading/title element
	 */
	@FindBy(xpath = "//h1[@class='oxd-text oxd-text--h1']")
	public WebElement pageHeading;
	
	/**
	 * Sidebar/Navigation panel toggle (for mobile/collapse)
	 */
	@FindBy(xpath = "//button[@class='oxd-icon-button' and contains(@class, 'sidenav-toggle')]")
	public WebElement sidebarToggle;
	
	/**
	 * Main content area
	 */
	@FindBy(xpath = "//div[@class='oxd-layout-context']")
	public WebElement mainContent;
	
	/**
	 * Left sidebar navigation
	 */
	@FindBy(xpath = "//nav[@class='oxd-navbar']")
	public WebElement sidebarNavigation;

	// ==================== COMMON UTILITY METHODS ====================

	/**
	 * Click on user profile icon to open dropdown menu
	 */
	public void clickUserProfileIcon() {
		userProfileIcon.click();
	}

	/**
	 * Click on Logout option from profile menu
	 */
	public void clickLogout() {
		profileLogout.click();
	}

	/**
	 * Click on Change Password option from profile menu
	 */
	public void clickChangePassword() {
		profileChangePassword.click();
	}

	/**
	 * Navigate to Dashboard
	 */
	public void navigateToDashboard() {
		menuDashboard.click();
	}

	/**
	 * Navigate to PIM
	 */
	public void navigateToPIM() {
		menuPIM.click();
	}

	/**
	 * Navigate to Leave
	 */
	public void navigateToLeave() {
		menuLeave.click();
	}

	/**
	 * Navigate to Time
	 */
	public void navigateToTime() {
		menuTime.click();
	}

	/**
	 * Navigate to Recruitment
	 */
	public void navigateToRecruitment() {
		menuRecruitment.click();
	}

	/**
	 * Navigate to My Info
	 */
	public void navigateToMyInfo() {
		menuMyInfo.click();
	}

	/**
	 * Navigate to Performance
	 */
	public void navigateToPerformance() {
		menuPerformance.click();
	}

	/**
	 * Navigate to Admin
	 */
	public void navigateToAdmin() {
		menuAdmin.click();
	}

	/**
	 * Navigate to Buzz
	 */
	public void navigateToBuzz() {
		menuBuzz.click();
	}

	/**
	 * Get page heading text
	 */
	public String getPageHeadingText() {
		return pageHeading.getText();
	}

	/**
	 * Get current driver
	 */
	public WebDriver getDriver() {
		return driver;
	}
	
	public void explicitWait(WebElement element) {
		try {
			wait.until(org.openqa.selenium.support.ui.ExpectedConditions.visibilityOf(element));
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
}
