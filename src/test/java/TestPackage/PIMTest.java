package TestPackage;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;
import org.testng.SkipException;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import BasePackage.BaseClass;

public class PIMTest extends BaseClass {

	private static final By PIM_PAGE_HEADING = By.xpath("//h5[text()='Employee Information']");
	private static final By RESULT_ROWS = By.cssSelector(".oxd-table-card");
	private static final By SEARCH_BUTTON = By.xpath("//button[@type='submit']");
	private static final By RESET_BUTTON = By.xpath("//button[contains(., 'Reset')]");
	private static final By EMPLOYEE_NAME_INPUT = By.xpath("//label[text()='Employee Name']/ancestor::div[contains(@class,'oxd-input-group')]//input");
	private static final By EMPLOYEE_ID_INPUT = By.xpath("//label[text()='Employee Id']/ancestor::div[contains(@class,'oxd-input-group')]//input");
	private static final By AUTOCOMPLETE_OPTION = By.xpath("//div[@role='option']//span");
	private static final By NO_RECORDS_MESSAGE = By.xpath("//span[text()='No Records Found']");

	@BeforeMethod
	public void loginAndOpenPIMPage() {
		validlogin();
		getWait().until(ExpectedConditions.elementToBeClickable(dashboard.menuPIM));
		dashboard.navigateToPIM();
		getWait().until(ExpectedConditions.urlContains("pim"));
		getWait().until(ExpectedConditions.visibilityOfElementLocated(PIM_PAGE_HEADING));
	}

	@Test(priority = 1, description = "Verify user can navigate to PIM page from menu")
	public void testPIMPageNavigationFromMenu() {
		Assert.assertTrue(getCurrentURL().contains("pim"), "PIM URL should contain 'pim'");
		Assert.assertEquals(getWait().until(ExpectedConditions.visibilityOfElementLocated(PIM_PAGE_HEADING)).getText(),
				"Employee Information", "PIM employee information heading should be visible");
	}

	@Test(priority = 2, description = "Verify PIM search works with employee id")
	public void testSearchEmployeeById() {
		String employeeId = getFirstEmployeeCellText(1);
		if (employeeId.isEmpty()) {
			throw new SkipException("No employee id is available in the PIM employee list.");
		}

		typeInto(EMPLOYEE_ID_INPUT, employeeId);
		clickSearch();
		waitForSearchResults();

		Assert.assertTrue(hasVisibleResultRows(), "Search by employee id should return at least one record");
		for (WebElement row : getDriver().findElements(RESULT_ROWS)) {
			Assert.assertEquals(getCellText(row, 1), employeeId, "Each result should match the searched employee id");
		}
	}

	@Test(priority = 3, description = "Verify PIM search works with employee name")
	public void testSearchEmployeeByName() {
		String firstName = getFirstEmployeeCellText(2);
		String lastName = getFirstEmployeeCellText(3);
		String employeeName = (firstName + " " + lastName).trim();
		if (employeeName.isEmpty()) {
			throw new SkipException("No employee name is available in the PIM employee list.");
		}

		selectEmployeeName(employeeName);
		clickSearch();
		waitForSearchResults();

		Assert.assertTrue(hasVisibleResultRows(), "Search by employee name should return at least one record");
		Assert.assertTrue(getDriver().findElement(RESULT_ROWS).getText().contains(firstName),
				"Search results should contain the searched employee first name");
	}

	@Test(priority = 4, description = "Verify reset clears PIM search criteria")
	public void testResetClearsSearchFilters() {
		String employeeId = getFirstEmployeeCellText(1);
		if (employeeId.isEmpty()) {
			throw new SkipException("No employee id is available in the PIM employee list.");
		}

		typeInto(EMPLOYEE_ID_INPUT, employeeId);
		clickSearch();
		waitForSearchResults();

		getWait().until(ExpectedConditions.elementToBeClickable(RESET_BUTTON)).click();
		getWait().until(ExpectedConditions.attributeToBe(getDriver().findElement(EMPLOYEE_ID_INPUT), "value", ""));

		Assert.assertEquals(getDriver().findElement(EMPLOYEE_ID_INPUT).getAttribute("value"), "",
				"Employee id search field should be cleared after reset");
		Assert.assertEquals(getDriver().findElement(EMPLOYEE_NAME_INPUT).getAttribute("value"), "",
				"Employee name search field should be cleared after reset");
	}

	private void clickSearch() {
		getWait().until(ExpectedConditions.elementToBeClickable(SEARCH_BUTTON)).click();
	}

	private void typeInto(By locator, String value) {
		WebElement input = getWait().until(ExpectedConditions.elementToBeClickable(locator));
		input.sendKeys(Keys.chord(Keys.CONTROL, "a"));
		input.sendKeys(Keys.DELETE);
		input.sendKeys(value);
	}

	private void selectEmployeeName(String employeeName) {
		typeInto(EMPLOYEE_NAME_INPUT, employeeName);
		try {
			getWait().until(ExpectedConditions.elementToBeClickable(AUTOCOMPLETE_OPTION)).click();
		} catch (Exception e) {
			getDriver().findElement(EMPLOYEE_NAME_INPUT).sendKeys(Keys.TAB);
		}
	}

	private String getFirstEmployeeCellText(int cellIndex) {
		WebElement firstRow = getFirstResultRow();
		return getCellText(firstRow, cellIndex);
	}

	private WebElement getFirstResultRow() {
		getWait().until(ExpectedConditions.or(
				ExpectedConditions.visibilityOfElementLocated(RESULT_ROWS),
				ExpectedConditions.visibilityOfElementLocated(NO_RECORDS_MESSAGE)));
		if (!hasVisibleResultRows()) {
			throw new SkipException("No employee records are available on the PIM page.");
		}
		return getDriver().findElements(RESULT_ROWS).get(0);
	}

	private String getCellText(WebElement row, int cellIndex) {
		List<WebElement> cells = row.findElements(By.cssSelector(".oxd-table-cell"));
		if (cells.size() <= cellIndex) {
			return "";
		}
		return cells.get(cellIndex).getText().trim();
	}

	private boolean hasVisibleResultRows() {
		List<WebElement> rows = getDriver().findElements(RESULT_ROWS);
		return !rows.isEmpty() && rows.get(0).isDisplayed();
	}

	private void waitForSearchResults() {
		getWait().until(ExpectedConditions.or(
				ExpectedConditions.visibilityOfElementLocated(RESULT_ROWS),
				ExpectedConditions.visibilityOfElementLocated(NO_RECORDS_MESSAGE)));
	}
}
