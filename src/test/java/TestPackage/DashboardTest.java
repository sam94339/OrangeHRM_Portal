package TestPackage;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import BasePackage.BaseClass;
import Pages.DashBoard;
import Pages.LoginPage;

/**
 * DashboardTest - Comprehensive test suite for OrangeHRM Dashboard Page
 * Tests all major functionalities available on the dashboard after successful login
 * Covers page elements visibility, navigation, widgets, and user interactions
 */
public class DashboardTest extends BaseClass {

	/**
	 * Setup before test class - Login and navigate to dashboard
	 * This method runs once before all test methods in this class
	 */
	@BeforeMethod
	public void loginToDashboard() {
		validlogin();
	}

	// ==================== PAGE VERIFICATION TESTS ====================

	/**
	 * TC_001: Verify Dashboard Page Title/Heading
	 * Purpose: Validate that user is on the correct dashboard page
	 * Expected Result: Dashboard heading should be visible with text "Dashboard"
	 */
	@Test(priority = 1, description = "Verify Dashboard page heading is displayed correctly")
	public void testDashboardPageHeading() {
		String heading = dashboard.heading();
		Assert.assertEquals(heading, "Dashboard", "Dashboard heading should be 'Dashboard'");
		Assert.assertTrue(dashboard.isDashboardPageDisplayed(), "Dashboard page should be displayed");
	}

	/**
	 * TC_002: Verify Dashboard Container is Loaded
	 * Purpose: Ensure main dashboard container is properly rendered
	 * Expected Result: Dashboard container should be visible
	 */
	@Test(priority = 2, description = "Verify dashboard container element is displayed")
	public void testDashboardContainerIsDisplayed() {
		WebElement container = dashboard.getDashboardContainer();
		Assert.assertNotNull(container, "Dashboard container should not be null");
		Assert.assertTrue(container.isDisplayed(), "Dashboard container should be displayed");
	}

	/**
	 * TC_003: Verify Dashboard URL Contains 'dashboard'
	 * Purpose: Validate that user is navigated to the correct URL
	 * Expected Result: Current URL should contain 'dashboard' keyword
	 */
	@Test(priority = 3, description = "Verify dashboard URL is correct")
	public void testDashboardURL() {
		String currentURL = getCurrentURL();
		Assert.assertTrue(currentURL.contains("dashboard"), "URL should contain 'dashboard' keyword");
	}


	// ==================== QUICK LAUNCH SECTION TESTS ====================

	/**
	 * TC_004: Verify Quick Launch Section is Visible
	 * Purpose: Ensure Quick Launch section with quick links is displayed
	 * Expected Result: Quick Launch section should be present and visible
	 */
	@Test(priority = 4, description = "Verify Quick Launch section is visible")
	public void testQuickLaunchSectionVisibility() {
		try {
			getWait().until(ExpectedConditions.visibilityOf(dashboard.quickLaunchSection));
			Assert.assertTrue(dashboard.quickLaunchSection.isDisplayed(), 
				"Quick Launch section should be visible");
		} catch (Exception e) {
			Assert.fail("Quick Launch section is not visible: " + e.getMessage());
		}
	}

	/**
	 * TC_005: Verify Assign Leave Quick Link is Accessible
	 * Purpose: Validate that "Assign Leave" quick link is present and clickable
	 * Expected Result: Assign Leave link should be visible and clickable
	 */
	@Test(priority = 5, description = "Verify Assign Leave quick link is visible and clickable")
	public void testAssignLeaveQuickLink() {
		try {
			WebElement assignLeaveLink = getWait().until(
				ExpectedConditions.elementToBeClickable(dashboard.quickLinkAssignLeave));
			Assert.assertTrue(assignLeaveLink.isDisplayed(), "Assign Leave link should be visible");
			Assert.assertTrue(assignLeaveLink.isEnabled(), "Assign Leave link should be enabled");
		} catch (Exception e) {
			Assert.fail("Assign Leave link is not accessible: " + e.getMessage());
		}
	}

	/**
	 * TC_006: Verify Leave Requests Quick Link is Accessible
	 * Purpose: Validate that "Leave Requests" quick link is present and clickable
	 * Expected Result: Leave Requests link should be visible and clickable
	 */
	@Test(priority = 6, description = "Verify Leave Requests quick link is visible and clickable")
	public void testLeaveRequestsQuickLink() {
		try {
			WebElement leaveRequestsLink = getWait().until(
				ExpectedConditions.elementToBeClickable(dashboard.quickLinkLeaveRequests));
			Assert.assertTrue(leaveRequestsLink.isDisplayed(), "Leave Requests link should be visible");
			Assert.assertTrue(leaveRequestsLink.isEnabled(), "Leave Requests link should be enabled");
		} catch (Exception e) {
			Assert.fail("Leave Requests link is not accessible: " + e.getMessage());
		}
	}

	/**
	 * TC_007: Verify Timesheets Quick Link is Accessible
	 * Purpose: Validate that "Timesheets" quick link is present and clickable
	 * Expected Result: Timesheets link should be visible and clickable
	 */
	@Test(priority = 7, description = "Verify Timesheets quick link is visible and clickable")
	public void testTimesheetsQuickLink() {
		try {
			WebElement timesheetsLink = getWait().until(
				ExpectedConditions.elementToBeClickable(dashboard.quickLinkTimesheets));
			Assert.assertTrue(timesheetsLink.isDisplayed(), "Timesheets link should be visible");
			Assert.assertTrue(timesheetsLink.isEnabled(), "Timesheets link should be enabled");
		} catch (Exception e) {
			Assert.fail("Timesheets link is not accessible: " + e.getMessage());
		}
	}

	/**
	 * TC_008: Verify My Leave Quick Link is Accessible
	 * Purpose: Validate that "My Leave" quick link is present and clickable
	 * Expected Result: My Leave link should be visible and clickable
	 */
	@Test(priority = 8, description = "Verify My Leave quick link is visible and clickable")
	public void testMyLeaveQuickLink() {
		try {
			WebElement myLeaveLink = getWait().until(
				ExpectedConditions.elementToBeClickable(dashboard.quickLinkMyLeave));
			Assert.assertTrue(myLeaveLink.isDisplayed(), "My Leave link should be visible");
			Assert.assertTrue(myLeaveLink.isEnabled(), "My Leave link should be enabled");
		} catch (Exception e) {
			Assert.fail("My Leave link is not accessible: " + e.getMessage());
		}
	}

	/**
	 * TC_009: Verify My Timesheet Quick Link is Accessible
	 * Purpose: Validate that "My Timesheet" quick link is present and clickable
	 * Expected Result: My Timesheet link should be visible and clickable
	 */
	@Test(priority = 9, description = "Verify My Timesheet quick link is visible and clickable")
	public void testMyTimesheetQuickLink() {
		try {
			WebElement myTimesheetLink = getWait().until(
				ExpectedConditions.elementToBeClickable(dashboard.quickLinkMyTimesheet));
			Assert.assertTrue(myTimesheetLink.isDisplayed(), "My Timesheet link should be visible");
			Assert.assertTrue(myTimesheetLink.isEnabled(), "My Timesheet link should be enabled");
		} catch (Exception e) {
			Assert.fail("My Timesheet link is not accessible: " + e.getMessage());
		}
	}

	/**
	 * TC_010: Verify Employee Directory Quick Link is Accessible
	 * Purpose: Validate that "Employee Directory" quick link is present and clickable
	 * Expected Result: Employee Directory link should be visible and clickable
	 */
	@Test(priority = 10, description = "Verify Employee Directory quick link is visible and clickable")
	public void testEmployeeDirectoryQuickLink() {
		try {
			WebElement empDirectoryLink = getWait().until(
				ExpectedConditions.elementToBeClickable(dashboard.quickLinkEmployeeDirectory));
			Assert.assertTrue(empDirectoryLink.isDisplayed(), "Employee Directory link should be visible");
			Assert.assertTrue(empDirectoryLink.isEnabled(), "Employee Directory link should be enabled");
		} catch (Exception e) {
			Assert.fail("Employee Directory link is not accessible: " + e.getMessage());
		}
	}

	// ==================== WIDGETS/CARDS SECTION TESTS ====================

	/**
	 * TC_011: Verify Employees on Leave Today Widget is Visible
	 * Purpose: Ensure the "Employees on Leave Today" widget is displayed on dashboard
	 * Expected Result: Widget should be visible with proper heading
	 */
	@Test(priority = 11, description = "Verify Employees on Leave Today widget is visible")
	public void testEmployeesOnLeaveTodayWidgetVisibility() {
		try {
			getWait().until(ExpectedConditions.visibilityOf(dashboard.employeesOnLeaveTodayWidget));
			Assert.assertTrue(dashboard.employeesOnLeaveTodayWidget.isDisplayed(), 
				"Employees on Leave Today widget should be visible");
		} catch (Exception e) {
			Assert.fail("Employees on Leave Today widget is not visible: " + e.getMessage());
		}
	}

	/**
	 * TC_012: Verify Employees Leave List is Accessible
	 * Purpose: Validate that employee leave list within the widget is accessible
	 * Expected Result: Leave list should be present and viewable
	 */
	@Test(priority = 12, description = "Verify employee leave list is accessible")
	public void testEmployeesLeaveListAccessibility() {
		try {
			getWait().until(ExpectedConditions.presenceOfElementLocated(
				org.openqa.selenium.By.xpath("//div[@class='orangehrm-leave-today-list']")));
			Assert.assertTrue(dashboard.employeesLeaveList.isDisplayed(), 
				"Employee leave list should be accessible");
		} catch (Exception e) {
			Assert.fail("Employee leave list is not accessible: " + e.getMessage());
		}
	}

	/**
	 * TC_013: Verify Latest News/Recent Actions Widget is Visible
	 * Purpose: Ensure the "Latest News" widget is displayed on dashboard
	 * Expected Result: Latest News widget should be visible
	 */
	@Test(priority = 13, description = "Verify Latest News widget is visible")
	public void testLatestNewsWidgetVisibility() {
		try {
			getWait().until(ExpectedConditions.visibilityOf(dashboard.latestNewsWidget));
			Assert.assertTrue(dashboard.latestNewsWidget.isDisplayed(), 
				"Latest News widget should be visible");
		} catch (Exception e) {
			Assert.fail("Latest News widget is not visible: " + e.getMessage());
		}
	}

	/**
	 * TC_014: Verify News Feed Container is Loaded
	 * Purpose: Validate that news feed content within the widget is loaded
	 * Expected Result: News feed container should be present and viewable
	 */
	@Test(priority = 14, description = "Verify news feed container is loaded")
	public void testNewsFeedContainerLoading() {
		try {
			getWait().until(ExpectedConditions.presenceOfElementLocated(
				org.openqa.selenium.By.xpath("//div[@class='orangehrm-feed-list']")));
			Assert.assertTrue(dashboard.newsFeedContainer.isDisplayed(), 
				"News feed container should be loaded");
		} catch (Exception e) {
			Assert.fail("News feed container is not loaded: " + e.getMessage());
		}
	}

	/**
	 * TC_015: Verify Holidays Widget is Visible
	 * Purpose: Ensure the "Holidays" widget is displayed on dashboard
	 * Expected Result: Holidays widget should be visible
	 */
	@Test(priority = 15, description = "Verify Holidays widget is visible")
	public void testHolidaysWidgetVisibility() {
		try {
			getWait().until(ExpectedConditions.visibilityOf(dashboard.holidaysWidget));
			Assert.assertTrue(dashboard.holidaysWidget.isDisplayed(), 
				"Holidays widget should be visible");
		} catch (Exception e) {
			Assert.fail("Holidays widget is not visible: " + e.getMessage());
		}
	}

	/**
	 * TC_016: Verify Absent Today Widget is Visible
	 * Purpose: Ensure the "Absent Today" widget is displayed on dashboard
	 * Expected Result: Absent Today widget should be visible
	 */
	@Test(priority = 16, description = "Verify Absent Today widget is visible")
	public void testAbsentTodayWidgetVisibility() {
		try {
			getWait().until(ExpectedConditions.visibilityOf(dashboard.absentTodayWidget));
			Assert.assertTrue(dashboard.absentTodayWidget.isDisplayed(), 
				"Absent Today widget should be visible");
		} catch (Exception e) {
			Assert.fail("Absent Today widget is not visible: " + e.getMessage());
		}
	}

	/**
	 * TC_017: Verify Company Banner is Displayed
	 * Purpose: Ensure company banner/logo is visible on the dashboard
	 * Expected Result: Company banner should be displayed
	 */
	@Test(priority = 17, description = "Verify company banner is displayed")
	public void testCompanyBannerVisibility() {
		try {
			getWait().until(ExpectedConditions.visibilityOf(dashboard.companyBanner));
			Assert.assertTrue(dashboard.companyBanner.isDisplayed(), 
				"Company banner should be displayed");
		} catch (Exception e) {
			Assert.fail("Company banner is not visible: " + e.getMessage());
		}
	}

	// ==================== STATISTICS SECTION TESTS ====================

	/**
	 * TC_018: Verify Employee Statistics Section is Visible
	 * Purpose: Ensure employee statistics section is displayed on dashboard
	 * Expected Result: Statistics section should be visible
	 */
	@Test(priority = 18, description = "Verify employee statistics section is visible")
	public void testStatisticsSectionVisibility() {
		try {
			getWait().until(ExpectedConditions.visibilityOf(dashboard.statisticsSection));
			Assert.assertTrue(dashboard.statisticsSection.isDisplayed(), 
				"Statistics section should be visible");
		} catch (Exception e) {
			Assert.fail("Statistics section is not visible: " + e.getMessage());
		}
	}

	/**
	 * TC_019: Verify Total Employees Count is Displayed
	 * Purpose: Validate that total employee count is shown in statistics
	 * Expected Result: Total employees count should be visible with a numeric value
	 */
	@Test(priority = 19, description = "Verify total employees count is displayed")
	public void testTotalEmployeesCountDisplay() {
		try {
			getWait().until(ExpectedConditions.visibilityOf(dashboard.totalEmployeesCount));
			String count = dashboard.totalEmployeesCount.getText().trim();
			Assert.assertNotNull(count, "Total employees count should not be null");
			Assert.assertFalse(count.isEmpty(), "Total employees count should not be empty");
			Assert.assertTrue(isNumeric(count), "Total employees count should be numeric");
		} catch (Exception e) {
			Assert.fail("Total employees count is not displayed correctly: " + e.getMessage());
		}
	}

	// ==================== USER PROFILE & HEADER NAVIGATION TESTS ====================

	/**
	 * TC_020: Verify User Profile Icon is Accessible
	 * Purpose: Validate that user profile icon in header is present and clickable
	 * Expected Result: User profile icon should be visible and clickable
	 */
	@Test(priority = 20, description = "Verify user profile icon is accessible")
	public void testUserProfileIconAccessibility() {
		try {
			WebElement profileIcon = getWait().until(
				ExpectedConditions.elementToBeClickable(dashboard.userProfileIcon));
			Assert.assertTrue(profileIcon.isDisplayed(), "User profile icon should be visible");
			Assert.assertTrue(profileIcon.isEnabled(), "User profile icon should be enabled");
		} catch (Exception e) {
			Assert.fail("User profile icon is not accessible: " + e.getMessage());
		}
	}

	/**
	 * TC_021: Verify User Profile Dropdown Can Be Opened
	 * Purpose: Validate that clicking profile icon opens the dropdown menu
	 * Expected Result: Profile dropdown should be visible after clicking profile icon
	 */
	@Test(priority = 21, description = "Verify user profile dropdown can be opened")
	public void testUserProfileDropdownOpening() {
		try {
			dashboard.clickUserProfileIcon();
			getWait().until(ExpectedConditions.visibilityOf(dashboard.userProfileDropdown));
			Assert.assertTrue(dashboard.userProfileDropdown.isDisplayed(), 
				"User profile dropdown should be visible after clicking profile icon");
		} catch (Exception e) {
			Assert.fail("User profile dropdown could not be opened: " + e.getMessage());
		}
	}

	/**
	 * TC_022: Verify Dashboard Menu Option is Accessible
	 * Purpose: Validate that Dashboard menu option is available for navigation
	 * Expected Result: Dashboard menu should be visible and clickable
	 */
	@Test(priority = 22, description = "Verify Dashboard menu option is accessible")
	public void testDashboardMenuOption() {
		try {
			WebElement dashboardMenu = getWait().until(
				ExpectedConditions.elementToBeClickable(dashboard.menuDashboard));
			Assert.assertTrue(dashboardMenu.isDisplayed(), "Dashboard menu should be visible");
			Assert.assertTrue(dashboardMenu.isEnabled(), "Dashboard menu should be enabled");
		} catch (Exception e) {
			Assert.fail("Dashboard menu option is not accessible: " + e.getMessage());
		}
	}

	/**
	 * TC_023: Verify PIM Menu Option is Accessible
	 * Purpose: Validate that PIM (Personnel Info Management) menu is available
	 * Expected Result: PIM menu should be visible and clickable
	 */
	@Test(priority = 23, description = "Verify PIM menu option is accessible")
	public void testPIMMenuOption() {
		try {
			WebElement pimMenu = getWait().until(
				ExpectedConditions.elementToBeClickable(dashboard.menuPIM));
			Assert.assertTrue(pimMenu.isDisplayed(), "PIM menu should be visible");
			Assert.assertTrue(pimMenu.isEnabled(), "PIM menu should be enabled");
		} catch (Exception e) {
			Assert.fail("PIM menu option is not accessible: " + e.getMessage());
		}
	}

	/**
	 * TC_024: Verify Leave Menu Option is Accessible
	 * Purpose: Validate that Leave menu is available for navigation
	 * Expected Result: Leave menu should be visible and clickable
	 */
	@Test(priority = 24, description = "Verify Leave menu option is accessible")
	public void testLeaveMenuOption() {
		try {
			WebElement leaveMenu = getWait().until(
				ExpectedConditions.elementToBeClickable(dashboard.menuLeave));
			Assert.assertTrue(leaveMenu.isDisplayed(), "Leave menu should be visible");
			Assert.assertTrue(leaveMenu.isEnabled(), "Leave menu should be enabled");
		} catch (Exception e) {
			Assert.fail("Leave menu option is not accessible: " + e.getMessage());
		}
	}

	/**
	 * TC_025: Verify Time Menu Option is Accessible
	 * Purpose: Validate that Time (Timesheet) menu is available
	 * Expected Result: Time menu should be visible and clickable
	 */
	@Test(priority = 25, description = "Verify Time menu option is accessible")
	public void testTimeMenuOption() {
		try {
			WebElement timeMenu = getWait().until(
				ExpectedConditions.elementToBeClickable(dashboard.menuTime));
			Assert.assertTrue(timeMenu.isDisplayed(), "Time menu should be visible");
			Assert.assertTrue(timeMenu.isEnabled(), "Time menu should be enabled");
		} catch (Exception e) {
			Assert.fail("Time menu option is not accessible: " + e.getMessage());
		}
	}

	// ==================== NAVIGATION & ACTION TESTS ====================

	/**
	 * TC_026: Verify Logout Functionality
	 * Purpose: Validate that user can logout from the dashboard
	 * Expected Result: User should be redirected to login page after logout
	 */
	@Test(priority = 26, description = "Verify logout functionality works correctly")
	public void testLogoutFunctionality() {
		try {
			dashboard.clickUserProfileIcon();
			getWait().until(ExpectedConditions.elementToBeClickable(dashboard.profileLogout));
			dashboard.clickLogout();
			getWait().until(ExpectedConditions.urlContains("login"));
			String currentURL = getCurrentURL();
			Assert.assertTrue(currentURL.contains("login"), 
				"User should be redirected to login page after logout");
		} catch (Exception e) {
			Assert.fail("Logout functionality failed: " + e.getMessage());
		}
	}


	/**
	 * TC_027: Verify Change Password Option is Accessible
	 * Purpose: Validate that Change Password option is available in profile menu
	 * Expected Result: Change Password option should be visible and clickable
	 */
	@Test(priority = 27, description = "Verify Change Password option is accessible")
	public void testChangePasswordOption() {
		try {
			dashboard.clickUserProfileIcon();
			getWait().until(ExpectedConditions.elementToBeClickable(dashboard.profileChangePassword));
			Assert.assertTrue(dashboard.profileChangePassword.isDisplayed(), 
				"Change Password option should be visible");
			Assert.assertTrue(dashboard.profileChangePassword.isEnabled(), 
				"Change Password option should be enabled");
		} catch (Exception e) {
			Assert.fail("Change Password option is not accessible: " + e.getMessage());
		}
	}

	/**
	 * TC_028: Verify Page Heading Text is Not Empty
	 * Purpose: Validate that page heading has proper text content
	 * Expected Result: Page heading should contain non-empty text
	 */
	@Test(priority = 28, description = "Verify page heading text is not empty")
	public void testPageHeadingNotEmpty() {
		try {
			String headingText = dashboard.getPageHeadingText();
			Assert.assertNotNull(headingText, "Page heading text should not be null");
			Assert.assertFalse(headingText.trim().isEmpty(), "Page heading text should not be empty");
		} catch (Exception e) {
			Assert.fail("Page heading text verification failed: " + e.getMessage());
		}
	}

	/**
	 * TC_029: Verify Sidebar Navigation is Available
	 * Purpose: Validate that sidebar navigation is displayed on dashboard
	 * Expected Result: Sidebar navigation should be visible
	 */
	@Test(priority = 29, description = "Verify sidebar navigation is available")
	public void testSidebarNavigationAvailability() {
		try {
			getWait().until(ExpectedConditions.visibilityOf(dashboard.sidebarNavigation));
			Assert.assertTrue(dashboard.sidebarNavigation.isDisplayed(), 
				"Sidebar navigation should be visible");
		} catch (Exception e) {
			Assert.fail("Sidebar navigation is not available: " + e.getMessage());
		}
	}

	/**
	 * TC_030: Verify Main Content Area is Displayed
	 * Purpose: Validate that main content area of dashboard is visible
	 * Expected Result: Main content area should be displayed with content
	 */
	@Test(priority = 30, description = "Verify main content area is displayed")
	public void testMainContentAreaDisplay() {
		try {
			getWait().until(ExpectedConditions.visibilityOf(dashboard.mainContent));
			Assert.assertTrue(dashboard.mainContent.isDisplayed(), 
				"Main content area should be displayed");
		} catch (Exception e) {
			Assert.fail("Main content area is not displayed: " + e.getMessage());
		}
	}

	// ==================== HELPER METHODS ====================

	/**
	 * Helper method to check if a string is numeric
	 * @param str - String to be validated
	 * @return true if string contains only numeric values, false otherwise
	 */
	private boolean isNumeric(String str) {
		if (str == null || str.isEmpty()) {
			return false;
		}
		try {
			Integer.parseInt(str);
			return true;
		} catch (NumberFormatException e) {
			return false;
		}
	}
}
