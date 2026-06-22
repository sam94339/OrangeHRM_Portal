# Dashboard Test Suite - Quick Reference Guide

## 📋 Complete Test Case List

### Category 1: Page Verification Tests
| TC# | Test Name | Purpose | Key Assertion |
|-----|-----------|---------|---------------|
| TC_001 | testDashboardPageHeading | Verify page title | Heading = "Dashboard" |
| TC_002 | testDashboardContainerIsDisplayed | Verify container loaded | Container is displayed |
| TC_003 | testDashboardURL | Verify correct URL | URL contains 'dashboard' |

### Category 2: Quick Launch Section Tests
| TC# | Test Name | Quick Link | Assertion |
|-----|-----------|-----------|-----------|
| TC_004 | testQuickLaunchSectionVisibility | Quick Launch Panel | Section is visible |
| TC_005 | testAssignLeaveQuickLink | Assign Leave | Link visible & enabled |
| TC_006 | testLeaveRequestsQuickLink | Leave Requests | Link visible & enabled |
| TC_007 | testTimesheetsQuickLink | Timesheets | Link visible & enabled |
| TC_008 | testMyLeaveQuickLink | My Leave | Link visible & enabled |
| TC_009 | testMyTimesheetQuickLink | My Timesheet | Link visible & enabled |
| TC_010 | testEmployeeDirectoryQuickLink | Employee Directory | Link visible & enabled |

### Category 3: Dashboard Widgets Tests
| TC# | Test Name | Widget | Assertion |
|-----|-----------|--------|-----------|
| TC_011 | testEmployeesOnLeaveTodayWidgetVisibility | Employees on Leave Today | Widget visible |
| TC_012 | testEmployeesLeaveListAccessibility | Employee Leave List | List is accessible |
| TC_013 | testLatestNewsWidgetVisibility | Latest News | Widget visible |
| TC_014 | testNewsFeedContainerLoading | News Feed | Container loaded |
| TC_015 | testHolidaysWidgetVisibility | Holidays | Widget visible |
| TC_016 | testAbsentTodayWidgetVisibility | Absent Today | Widget visible |
| TC_017 | testCompanyBannerVisibility | Company Banner | Banner visible |

### Category 4: Statistics Tests
| TC# | Test Name | Statistic | Assertion |
|-----|-----------|-----------|-----------|
| TC_018 | testStatisticsSectionVisibility | Stats Section | Section visible |
| TC_019 | testTotalEmployeesCountDisplay | Employee Count | Count is numeric |

### Category 5: Profile & Navigation Tests
| TC# | Test Name | Element | Assertion |
|-----|-----------|---------|-----------|
| TC_020 | testUserProfileIconAccessibility | Profile Icon | Icon visible & clickable |
| TC_021 | testUserProfileDropdownOpening | Profile Dropdown | Dropdown opens |
| TC_022 | testDashboardMenuOption | Dashboard Menu | Menu visible & enabled |
| TC_023 | testPIMMenuOption | PIM Menu | Menu visible & enabled |
| TC_024 | testLeaveMenuOption | Leave Menu | Menu visible & enabled |
| TC_025 | testTimeMenuOption | Time Menu | Menu visible & enabled |

### Category 6: Navigation & Actions Tests
| TC# | Test Name | Action | Expected Result |
|-----|-----------|--------|-----------------|
| TC_026 | testLogoutFunctionality | Click Logout | Redirected to login |
| TC_027 | testChangePasswordOption | Open Profile Menu | Change Password visible |
| TC_028 | testPageHeadingNotEmpty | Get Heading Text | Heading not empty |
| TC_029 | testSidebarNavigationAvailability | Check Sidebar | Sidebar visible |
| TC_030 | testMainContentAreaDisplay | Check Content | Content visible |

---

## 🎯 Test Execution Statistics

```
Total Test Cases: 30
Test Categories: 6
Estimated Execution Time: 3-5 minutes (all tests)
Success Criteria: 100% pass rate
```

---

## 🔧 Test Prerequisites

✅ Valid login credentials (Admin/admin123)
✅ Dashboard page must be accessible
✅ All page elements must be properly loaded
✅ WebDriver initialized with explicit wait timeout of 10 seconds
✅ Network connectivity to OrangeHRM portal

---

## 📊 Test Coverage Matrix

```
Dashboard Elements:
├── Header Section
│   ├── Profile Icon ✓ (TC_020, TC_021)
│   └── Navigation Menu ✓ (TC_022-TC_025)
├── Quick Launch Section
│   ├── Panel ✓ (TC_004)
│   └── 6 Quick Links ✓ (TC_005-TC_010)
├── Widgets Section
│   ├── Leave Today ✓ (TC_011, TC_012)
│   ├── Latest News ✓ (TC_013, TC_014)
│   ├── Holidays ✓ (TC_015)
│   ├── Absent Today ✓ (TC_016)
│   └── Company Banner ✓ (TC_017)
├── Statistics Section
│   ├── Stats Panel ✓ (TC_018)
│   └── Employee Count ✓ (TC_019)
├── Navigation
│   ├── Sidebar ✓ (TC_029)
│   ├── Main Content ✓ (TC_030)
│   └── Logout ✓ (TC_026)
└── Page Verification
    ├── Heading ✓ (TC_001, TC_028)
    ├── Container ✓ (TC_002)
    └── URL ✓ (TC_003)
```

---

## 🚀 Running Tests

### Using TestNG (Single Test)
```bash
mvn test -Dtest=DashboardTest#testDashboardPageHeading
```

### Using TestNG (All Tests)
```bash
mvn test -Dtest=DashboardTest
```

### Using TestNG (Priority Range)
```bash
mvn test -Dtest=DashboardTest -Dpriority=1-15
```

---

## ✅ Quality Metrics

| Metric | Value |
|--------|-------|
| Code Coverage | High |
| Test Isolation | Yes (BeforeClass setup) |
| Exception Handling | Yes (try-catch blocks) |
| Assertions per Test | 1-3 |
| Wait Strategies | Explicit & Element waits |
| Logging | Built-in assertions |

---

## 📝 Test Data

**Credentials Used:**
- Username: `Admin`
- Password: `admin123`

**Expected Values:**
- Dashboard Heading: `Dashboard`
- Page URL Pattern: `contains 'dashboard'`
- Login URL Pattern: `contains 'login'`

---

## 🐛 Debugging Tips

If a test fails:
1. Check WebDriver wait timeout (default: 10 seconds)
2. Verify element locators in DashBoard.java
3. Ensure page elements are fully loaded
4. Check network connectivity
5. Review console logs for exception messages
6. Take screenshot for visual verification

---

## 📚 Related Files

- **Test Class:** `DashboardTest.java`
- **Page Object:** `DashBoard.java`
- **Base Class:** `BaseClass.java`
- **Login Page:** `LoginPage.java`
- **Documentation:** `DASHBOARD_TEST_CASES_DOCUMENTATION.md`

---

## 📞 Support

For test execution issues or enhancements, refer to:
- Test comments in source code
- Exception messages in console output
- Test description annotations
- Page Object Model locators

---

**Last Updated:** 02-June-2026
**Version:** 1.0
**Status:** Ready for Execution ✅
