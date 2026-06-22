package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;

import Abstract.AbstractClass;
import java.time.Duration;

/**
 * DashBoard Page Class - Handles all dashboard-related elements
 * This page is accessed after successful login to OrangeHRM portal
 * Uses Page Object Model (POM) with @FindBy annotations
 */
public class DashBoard extends AbstractClass {
	
	private WebDriverWait wait;
	
	// ==================== DASHBOARD HEADER LOCATORS ====================
	
	/**
	 * Dashboard main heading/title
	 */
	@FindBy(xpath = "//h6[text()='Dashboard']")
	public WebElement dashboardHeading;
	
	/**
	 * Dashboard page container
	 */
	@FindBy(xpath = "//div[@class='orangehrm-dashboard-container']")
	public WebElement dashboardContainer;
	
	// ==================== QUICK LINKS SECTION LOCATORS ====================
	
	/**
	 * Quick Launch panel/section
	 */
	@FindBy(xpath = "//h5[contains(text(), 'Quick Launch')]")
	public WebElement quickLaunchSection;
	
	/**
	 * Assign Leave quick link
	 */
	@FindBy(xpath = "//a[contains(text(), 'Assign Leave')]")
	public WebElement quickLinkAssignLeave;
	
	/**
	 * Leave Requests quick link
	 */
	@FindBy(xpath = "//a[contains(text(), 'Leave Requests')]")
	public WebElement quickLinkLeaveRequests;
	
	/**
	 * Timesheets quick link
	 */
	@FindBy(xpath = "//a[contains(text(), 'Timesheets')]")
	public WebElement quickLinkTimesheets;
	
	/**
	 * My Leave quick link
	 */
	@FindBy(xpath = "//a[contains(text(), 'My Leave')]")
	public WebElement quickLinkMyLeave;
	
	/**
	 * My Timesheet quick link
	 */
	@FindBy(xpath = "//a[contains(text(), 'My Timesheet')]")
	public WebElement quickLinkMyTimesheet;
	
	/**
	 * Employee Directory quick link
	 */
	@FindBy(xpath = "//a[contains(text(), 'Employee Directory')]")
	public WebElement quickLinkEmployeeDirectory;
	
	// ==================== WIDGETS/CARDS LOCATORS ====================
	
	/**
	 * Employees on Leave Today widget
	 */
	@FindBy(xpath = "//h5[contains(text(), 'Employees on Leave Today')]")
	public WebElement employeesOnLeaveTodayWidget;
	
	/**
	 * Employees on Leave Today - employee list
	 */
	@FindBy(xpath = "//div[@class='orangehrm-leave-today-list']")
	public WebElement employeesLeaveList;
	
	/**
	 * Recent Actions widget
	 */
	@FindBy(xpath = "//h5[contains(text(), 'Latest News')]")
	public WebElement latestNewsWidget;
	
	/**
	 * News feed container
	 */
	@FindBy(xpath = "//div[@class='orangehrm-feed-list']")
	public WebElement newsFeedContainer;
	
	/**
	 * Upcoming Holidays widget
	 */
	@FindBy(xpath = "//h5[contains(text(), 'Holidays')]")
	public WebElement holidaysWidget;
	
	/**
	 * Company banner/logo on dashboard
	 */
	@FindBy(xpath = "//div[@class='orangehrm-company-banner']")
	public WebElement companyBanner;
	
	// ==================== EMPLOYEE STATISTICS LOCATORS ====================
	
	/**
	 * Employee statistics section
	 */
	@FindBy(xpath = "//div[@class='orangehrm-stats']")
	public WebElement statisticsSection;
	
	/**
	 * Total employees count
	 */
	@FindBy(xpath = "//span[@class='orangehrm-stat-value']")
	public WebElement totalEmployeesCount;
	
	/**
	 * Absent today widget
	 */
	@FindBy(xpath = "//h5[contains(text(), 'Absent Today')]")
	public WebElement absentTodayWidget;
	
	// ==================== ACTION BUTTONS LOCATORS ====================
	
	/**
	 * Add Employee button
	 */
	@FindBy(xpath = "//button[contains(., 'Add Employee')]")
	public WebElement addEmployeeButton;
	
	/**
	 * View All Records link
	 */
	@FindBy(xpath = "//a[contains(text(), 'View All')]")
	public WebElement viewAllLink;
	
	// ==================== NOTIFICATION/MESSAGE LOCATORS ====================
	
	/**
	 * Welcome message/greeting on dashboard
	 */
	@FindBy(xpath = "//div[@class='orangehrm-greeting']")
	public WebElement welcomeMessage;
	
	/**
	 * Notification badge/icon
	 */
	@FindBy(xpath = "//div[@class='oxd-icon-badge']")
	public WebElement notificationBadge;
	
	// Constructor
	/**
	 * Constructor to initialize WebDriver and PageFactory elements
	 * PageFactory is automatically initialized via super() call to AbstractClass
	 * @param driver - WebDriver instance from test class
	 */
	public DashBoard(WebDriver driver) {
		super(driver);  // This initializes PageFactory through parent class
		this.driver = driver;
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	}
	
	// ==================== PAGE VERIFICATION METHODS ====================
	
	/**
	 * Verify if user is on dashboard page
	 * @return 
	 * @return true if dashboard heading is visible, false otherwise
	 */
	public String heading() {
			
			explicitWait(dashboardHeading);
			return dashboardHeading.getText();
		
	}
	
	public boolean isDashboardPageDisplayed() {
		try {
			wait.until(ExpectedConditions.visibilityOf(dashboardHeading));
			return dashboardHeading.isDisplayed();
		} catch (Exception e) {
			return false;
		}
	}
	
	/**
	 * Get the main dashboard container
	 * @return WebElement for dashboard container
	 */
	public WebElement getDashboardContainer() {
		return wait.until(ExpectedConditions.presenceOfElementLocated(
			By.xpath("//div[@class='orangehrm-dashboard-container']")));
	}

}
