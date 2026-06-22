# OrangeHRM Dashboard Test Suite - Comprehensive Test Cases

## Test Suite Overview
**File:** DashboardTest.java  
**Location:** src/test/java/TestPackage/  
**Purpose:** Comprehensive testing of OrangeHRM Dashboard page functionality  
**Test Framework:** TestNG with Selenium WebDriver  
**Total Test Cases:** 30

---

## Test Categories

### 1. PAGE VERIFICATION TESTS (TC_001 - TC_003)

#### TC_001: Verify Dashboard Page Title/Heading
- **Priority:** 1
- **Description:** Verify Dashboard page heading is displayed correctly
- **Purpose:** Validate that user is on the correct dashboard page
- **Expected Result:** Dashboard heading should be visible with text "Dashboard"
- **Method:** `testDashboardPageHeading()`
- **Assertions:** 
  - Dashboard heading text equals "Dashboard"
  - Dashboard page is displayed

#### TC_002: Verify Dashboard Container is Loaded
- **Priority:** 2
- **Description:** Verify dashboard container element is displayed
- **Purpose:** Ensure main dashboard container is properly rendered
- **Expected Result:** Dashboard container should be visible
- **Method:** `testDashboardContainerIsDisplayed()`
- **Assertions:**
  - Dashboard container is not null
  - Dashboard container is displayed

#### TC_003: Verify Dashboard URL Contains 'dashboard'
- **Priority:** 3
- **Description:** Verify dashboard URL is correct
- **Purpose:** Validate that user is navigated to the correct URL
- **Expected Result:** Current URL should contain 'dashboard' keyword
- **Method:** `testDashboardURL()`
- **Assertions:**
  - Current URL contains 'dashboard' keyword

---

### 2. QUICK LAUNCH SECTION TESTS (TC_004 - TC_010)

#### TC_004: Verify Quick Launch Section is Visible
- **Priority:** 4
- **Description:** Verify Quick Launch section is visible
- **Purpose:** Ensure Quick Launch section with quick links is displayed
- **Expected Result:** Quick Launch section should be present and visible
- **Method:** `testQuickLaunchSectionVisibility()`
- **Key Element:** `quickLaunchSection`

#### TC_005: Verify Assign Leave Quick Link is Accessible
- **Priority:** 5
- **Description:** Verify Assign Leave quick link is visible and clickable
- **Purpose:** Validate that "Assign Leave" quick link is present and clickable
- **Expected Result:** Assign Leave link should be visible and clickable
- **Method:** `testAssignLeaveQuickLink()`
- **Key Element:** `quickLinkAssignLeave`
- **Assertions:**
  - Link is displayed
  - Link is enabled

#### TC_006: Verify Leave Requests Quick Link is Accessible
- **Priority:** 6
- **Description:** Verify Leave Requests quick link is visible and clickable
- **Purpose:** Validate that "Leave Requests" quick link is present and clickable
- **Expected Result:** Leave Requests link should be visible and clickable
- **Method:** `testLeaveRequestsQuickLink()`
- **Key Element:** `quickLinkLeaveRequests`

#### TC_007: Verify Timesheets Quick Link is Accessible
- **Priority:** 7
- **Description:** Verify Timesheets quick link is visible and clickable
- **Purpose:** Validate that "Timesheets" quick link is present and clickable
- **Expected Result:** Timesheets link should be visible and clickable
- **Method:** `testTimesheetsQuickLink()`
- **Key Element:** `quickLinkTimesheets`

#### TC_008: Verify My Leave Quick Link is Accessible
- **Priority:** 8
- **Description:** Verify My Leave quick link is visible and clickable
- **Purpose:** Validate that "My Leave" quick link is present and clickable
- **Expected Result:** My Leave link should be visible and clickable
- **Method:** `testMyLeaveQuickLink()`
- **Key Element:** `quickLinkMyLeave`

#### TC_009: Verify My Timesheet Quick Link is Accessible
- **Priority:** 9
- **Description:** Verify My Timesheet quick link is visible and clickable
- **Purpose:** Validate that "My Timesheet" quick link is present and clickable
- **Expected Result:** My Timesheet link should be visible and clickable
- **Method:** `testMyTimesheetQuickLink()`
- **Key Element:** `quickLinkMyTimesheet`

#### TC_010: Verify Employee Directory Quick Link is Accessible
- **Priority:** 10
- **Description:** Verify Employee Directory quick link is visible and clickable
- **Purpose:** Validate that "Employee Directory" quick link is present and clickable
- **Expected Result:** Employee Directory link should be visible and clickable
- **Method:** `testEmployeeDirectoryQuickLink()`
- **Key Element:** `quickLinkEmployeeDirectory`

---

### 3. WIDGETS/CARDS SECTION TESTS (TC_011 - TC_017)

#### TC_011: Verify Employees on Leave Today Widget is Visible
- **Priority:** 11
- **Description:** Verify Employees on Leave Today widget is visible
- **Purpose:** Ensure the "Employees on Leave Today" widget is displayed on dashboard
- **Expected Result:** Widget should be visible with proper heading
- **Method:** `testEmployeesOnLeaveTodayWidgetVisibility()`
- **Key Element:** `employeesOnLeaveTodayWidget`

#### TC_012: Verify Employees Leave List is Accessible
- **Priority:** 12
- **Description:** Verify employee leave list is accessible
- **Purpose:** Validate that employee leave list within the widget is accessible
- **Expected Result:** Leave list should be present and viewable
- **Method:** `testEmployeesLeaveListAccessibility()`
- **Key Element:** `employeesLeaveList`

#### TC_013: Verify Latest News/Recent Actions Widget is Visible
- **Priority:** 13
- **Description:** Verify Latest News widget is visible
- **Purpose:** Ensure the "Latest News" widget is displayed on dashboard
- **Expected Result:** Latest News widget should be visible
- **Method:** `testLatestNewsWidgetVisibility()`
- **Key Element:** `latestNewsWidget`

#### TC_014: Verify News Feed Container is Loaded
- **Priority:** 14
- **Description:** Verify news feed container is loaded
- **Purpose:** Validate that news feed content within the widget is loaded
- **Expected Result:** News feed container should be present and viewable
- **Method:** `testNewsFeedContainerLoading()`
- **Key Element:** `newsFeedContainer`

#### TC_015: Verify Holidays Widget is Visible
- **Priority:** 15
- **Description:** Verify Holidays widget is visible
- **Purpose:** Ensure the "Holidays" widget is displayed on dashboard
- **Expected Result:** Holidays widget should be visible
- **Method:** `testHolidaysWidgetVisibility()`
- **Key Element:** `holidaysWidget`

#### TC_016: Verify Absent Today Widget is Visible
- **Priority:** 16
- **Description:** Verify Absent Today widget is visible
- **Purpose:** Ensure the "Absent Today" widget is displayed on dashboard
- **Expected Result:** Absent Today widget should be visible
- **Method:** `testAbsentTodayWidgetVisibility()`
- **Key Element:** `absentTodayWidget`

#### TC_017: Verify Company Banner is Displayed
- **Priority:** 17
- **Description:** Verify company banner is displayed
- **Purpose:** Ensure company banner/logo is visible on the dashboard
- **Expected Result:** Company banner should be displayed
- **Method:** `testCompanyBannerVisibility()`
- **Key Element:** `companyBanner`

---

### 4. STATISTICS SECTION TESTS (TC_018 - TC_019)

#### TC_018: Verify Employee Statistics Section is Visible
- **Priority:** 18
- **Description:** Verify employee statistics section is visible
- **Purpose:** Ensure employee statistics section is displayed on dashboard
- **Expected Result:** Statistics section should be visible
- **Method:** `testStatisticsSectionVisibility()`
- **Key Element:** `statisticsSection`

#### TC_019: Verify Total Employees Count is Displayed
- **Priority:** 19
- **Description:** Verify total employees count is displayed
- **Purpose:** Validate that total employee count is shown in statistics
- **Expected Result:** Total employees count should be visible with a numeric value
- **Method:** `testTotalEmployeesCountDisplay()`
- **Key Element:** `totalEmployeesCount`
- **Assertions:**
  - Total employees count is not null
  - Total employees count is not empty
  - Total employees count is numeric

---

### 5. USER PROFILE & HEADER NAVIGATION TESTS (TC_020 - TC_025)

#### TC_020: Verify User Profile Icon is Accessible
- **Priority:** 20
- **Description:** Verify user profile icon is accessible
- **Purpose:** Validate that user profile icon in header is present and clickable
- **Expected Result:** User profile icon should be visible and clickable
- **Method:** `testUserProfileIconAccessibility()`
- **Key Element:** `userProfileIcon`

#### TC_021: Verify User Profile Dropdown Can Be Opened
- **Priority:** 21
- **Description:** Verify user profile dropdown can be opened
- **Purpose:** Validate that clicking profile icon opens the dropdown menu
- **Expected Result:** Profile dropdown should be visible after clicking profile icon
- **Method:** `testUserProfileDropdownOpening()`
- **Key Elements:** `userProfileIcon`, `userProfileDropdown`
- **Actions:** Click on profile icon

#### TC_022: Verify Dashboard Menu Option is Accessible
- **Priority:** 22
- **Description:** Verify Dashboard menu option is accessible
- **Purpose:** Validate that Dashboard menu option is available for navigation
- **Expected Result:** Dashboard menu should be visible and clickable
- **Method:** `testDashboardMenuOption()`
- **Key Element:** `menuDashboard`

#### TC_023: Verify PIM Menu Option is Accessible
- **Priority:** 23
- **Description:** Verify PIM menu option is accessible
- **Purpose:** Validate that PIM (Personnel Info Management) menu is available
- **Expected Result:** PIM menu should be visible and clickable
- **Method:** `testPIMMenuOption()`
- **Key Element:** `menuPIM`

#### TC_024: Verify Leave Menu Option is Accessible
- **Priority:** 24
- **Description:** Verify Leave menu option is accessible
- **Purpose:** Validate that Leave menu is available for navigation
- **Expected Result:** Leave menu should be visible and clickable
- **Method:** `testLeaveMenuOption()`
- **Key Element:** `menuLeave`

#### TC_025: Verify Time Menu Option is Accessible
- **Priority:** 25
- **Description:** Verify Time menu option is accessible
- **Purpose:** Validate that Time (Timesheet) menu is available
- **Expected Result:** Time menu should be visible and clickable
- **Method:** `testTimeMenuOption()`
- **Key Element:** `menuTime`

---

### 6. NAVIGATION & ACTION TESTS (TC_026 - TC_030)

#### TC_026: Verify Logout Functionality
- **Priority:** 26
- **Description:** Verify logout functionality works correctly
- **Purpose:** Validate that user can logout from the dashboard
- **Expected Result:** User should be redirected to login page after logout
- **Method:** `testLogoutFunctionality()`
- **Key Elements:** `userProfileIcon`, `profileLogout`
- **Actions:** 
  - Click on profile icon
  - Click on logout option
  - Wait for redirect to login page
- **Assertions:**
  - Current URL contains 'login'

#### TC_027: Verify Change Password Option is Accessible
- **Priority:** 27
- **Description:** Verify Change Password option is accessible
- **Purpose:** Validate that Change Password option is available in profile menu
- **Expected Result:** Change Password option should be visible and clickable
- **Method:** `testChangePasswordOption()`
- **Key Elements:** `userProfileIcon`, `profileChangePassword`
- **Assertions:**
  - Change Password option is displayed
  - Change Password option is enabled

#### TC_028: Verify Page Heading Text is Not Empty
- **Priority:** 28
- **Description:** Verify page heading text is not empty
- **Purpose:** Validate that page heading has proper text content
- **Expected Result:** Page heading should contain non-empty text
- **Method:** `testPageHeadingNotEmpty()`
- **Assertions:**
  - Page heading text is not null
  - Page heading text is not empty

#### TC_029: Verify Sidebar Navigation is Available
- **Priority:** 29
- **Description:** Verify sidebar navigation is available
- **Purpose:** Validate that sidebar navigation is displayed on dashboard
- **Expected Result:** Sidebar navigation should be visible
- **Method:** `testSidebarNavigationAvailability()`
- **Key Element:** `sidebarNavigation`

#### TC_030: Verify Main Content Area is Displayed
- **Priority:** 30
- **Description:** Verify main content area is displayed
- **Purpose:** Validate that main content area of dashboard is visible
- **Expected Result:** Main content area should be displayed with content
- **Method:** `testMainContentAreaDisplay()`
- **Key Element:** `mainContent`

---

## Test Setup & Teardown

### BeforeClass Setup
- **Method:** `loginToDashboard()`
- **Execution:** Runs once before all test methods in the class
- **Actions:**
  1. Initialize LoginPage with current driver
  2. Perform login with valid credentials (Admin/admin123)
  3. Wait for dashboard URL to load
  4. Initialize Dashboard page object

---

## Test Coverage Summary

| Category | Test Count | Test Range |
|----------|-----------|-----------|
| Page Verification | 3 | TC_001 - TC_003 |
| Quick Launch Section | 7 | TC_004 - TC_010 |
| Widgets/Cards Section | 7 | TC_011 - TC_017 |
| Statistics Section | 2 | TC_018 - TC_019 |
| User Profile & Navigation | 6 | TC_020 - TC_025 |
| Navigation & Actions | 5 | TC_026 - TC_030 |
| **TOTAL** | **30** | **TC_001 - TC_030** |

---

## Key Features Tested

✅ Page Load & Rendering
✅ Dashboard Heading & URL Validation
✅ Quick Launch Links (6 different links)
✅ Dashboard Widgets (5 widgets)
✅ Employee Statistics
✅ User Profile Dropdown
✅ Main Navigation Menu (5 menu items)
✅ Logout Functionality
✅ Change Password Access
✅ Sidebar Navigation
✅ Main Content Area

---

## Execution Instructions

### Run All Tests
```bash
mvn test -Dtest=DashboardTest
```

### Run Tests by Priority
```bash
mvn test -Dtest=DashboardTest -Dpriority=1-10  # Page Verification & Quick Launch Tests
```

### Run Specific Test
```bash
mvn test -Dtest=DashboardTest#testDashboardPageHeading
```

---

## Test Credentials
- **Username:** Admin
- **Password:** admin123

---

## Notes
- All tests include proper exception handling with meaningful error messages
- Tests use explicit waits for element visibility and clickability
- Helper method `isNumeric()` validates numeric data
- Tests are independent and can run in any order
- Each test has descriptive comments for maintainability
