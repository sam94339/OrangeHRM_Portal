package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import Abstract.AbstractClass;

import org.openqa.selenium.support.ui.ExpectedConditions;

/**
 * LoginPage - Handles all login page elements and interactions
 * Uses Page Object Model (POM) with @FindBy annotations
 * Automatically initializes PageFactory elements
 */
public class LoginPage extends AbstractClass {
	
	private WebDriver driver;
	DashBoard dashboard;
	
	// ==================== LOGIN PAGE LOCATORS ====================
	
	/**
	 * Username input field
	 */
	@FindBy(xpath = "//input[@name='username']")
	public WebElement usernameInput;
	
	/**
	 * Password input field
	 */
	@FindBy(xpath = "//input[@name='password']")
	public WebElement passwordInput;
	
	/**
	 * Login button
	 */
	@FindBy(xpath = "//button[@type='submit']")
	public WebElement loginButton;
	
	/**
	 * Forgot password link
	 */
	@FindBy(xpath = "//p[@class='orangehrm-login-forgot-header']")
	public WebElement forgotPasswordLink;
	
	/**
	 * Invalid credentials alert message
	 */
	@FindBy(xpath = "//div[contains(@class,'oxd-alert-content')]")
	public WebElement invalidCredentialsMessage;
	
	/**
	 * Page title/heading
	 */
	@FindBy(xpath = "//h5[@class='orangehrm-login-title']")
	public WebElement pageTitle;
	
	/**
	 * Login form container
	 */
	@FindBy(xpath = "//form[@class='orangehrm-login-form']")
	public WebElement loginForm;
	
	/**
	 * Error message for input fields
	 */
	@FindBy(xpath = "//span[contains(@class,'oxd-input-field-error')]")
	public WebElement errorMessage;
	
	/**
	 * Login container
	 */
	@FindBy(xpath = "//div[@class='orangehrm-login-container']")
	public WebElement loginContainer;
	
	// Constructor
	/**
	 * Constructor to initialize WebDriver and PageFactory elements
	 * PageFactory is automatically initialized via super() call to AbstractClass
	 * @param driver - WebDriver instance from test class
	 */
	public LoginPage(WebDriver driver) {
		super(driver);
		this.driver = driver;
	}
	
	/**
	 * Get the username input field element
	 * @return WebElement for username input
	 */
	public WebElement getUsernameInput() {
		return wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//input[@name='username']")));
	}
	
	/**
	 * Get the password input field element
	 * @return WebElement for password input
	 */
	public WebElement getPasswordInput() {
		return wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//input[@name='password']")));
	}
	
	/**
	 * Get the login button element
	 * @return WebElement for login button
	 */
	public WebElement getLoginButton() {
		return wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//button[@type='submit']")));
	}
	
	/**
	 * Get the Forgot Password link element
	 * @return WebElement for forgot password link
	 */
	public WebElement getForgotPasswordLink() {
		return wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//p[@class='orangehrm-login-forgot-header']")));
	}
	
	/**
	 * Get the page title element
	 * @return WebElement for page title
	 */
	public WebElement getPageTitle() {
		return wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//h5[@class='orangehrm-login-title']")));
	}
	
	/**
	 * Get error message element (displayed when invalid credentials are entered)
	 * @return WebElement for error message
	 */
	public WebElement getErrorMessage() {
		return driver.findElement(By.xpath("//span[contains(@class,'oxd-input-field-error')]"));
	}
	
	/**
	 * Get invalid credentials alert element
	 * @return WebElement for invalid credentials message
	 */
	public WebElement getInvalidCredentialsMessage() {
		try {
			return wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[contains(@class,'oxd-alert-content')]")));
		} catch (Exception e) {
			return null;
		}
	}
	
	/**
	 * Get the invalid credentials alert text
	 * @return String text of invalid credentials message, or empty string if not present
	 */
	public String getInvalidCredentialsText() {
		try {
			wait.until(ExpectedConditions.visibilityOf(invalidCredentialsMessage));
			return invalidCredentialsMessage.getText().trim();
		} catch (Exception e) {
			return "";
		}
	}
	
	/**
	 * Login to OrangeHRM with username and password
	 * @param username - The username to enter
	 * @param password - The password to enter
	 * @return 
	 */
	public DashBoard login(String username, String password) {
		
		enterUsername(username);
		enterPassword(password);
		clickLoginButton();
		dashboard = new DashBoard(driver);
		return dashboard;
	}
	
	/**
	 * Enter username only
	 * @param username - The username to enter
	 */
	public void enterUsername(String username) {
		WebElement element = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//input[@name='username']")));
		element.clear();
		element.sendKeys(username);
	}
	
	/**
	 * Enter password only
	 * @param password - The password to enter
	 */
	public void enterPassword(String password) {
		WebElement element = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//input[@name='password']")));
		element.clear();
		element.sendKeys(password);
	}
	
	/**
	 * Click the login button
	 */
	public void clickLoginButton() {
		WebElement element = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[@type='submit']")));
		element.click();
	}
	
	/**
	 * Click the forgot password link
	 */
	public void clickForgotPasswordLink() {
		WebElement link = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//p[@class='orangehrm-login-forgot-header']")));
		link.click();
	}
	
	/**
	 * Check if login form is displayed
	 * @return boolean - true if login form is visible, false otherwise
	 */
	public boolean isLoginFormDisplayed() {
		try {
			WebElement form = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//form[@class='orangehrm-login-form']")));
			return form.isDisplayed();
		} catch (Exception e) {
			return false;
		}
	}
	
	/**
	 * Check if error message is displayed
	 * @return boolean - true if error message is visible, false otherwise
	 */
	public boolean isErrorMessageDisplayed() {
		try {
			WebElement errorMsg = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[contains(@class,'oxd-alert-content')]")));
			return errorMsg.isDisplayed();
		} catch (Exception e1) {
			try {
				WebElement fieldError = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[contains(@class,'oxd-input-field-error')]")));
				return fieldError.isDisplayed();
			} catch (Exception e2) {
				return false;
			}
		}
	}
	
	/**
	 * Get the text of page title
	 * @return String - Page title text
	 */
	public String getPageTitleText() {
		WebElement title = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//h5[@class='orangehrm-login-title']")));
		return title.getText();
	}
	
	/**
	 * Check if login button is enabled
	 * @return boolean - true if login button is enabled, false otherwise
	 */
	public boolean isLoginButtonEnabled() {
		try {
			WebElement button = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//button[@type='submit']")));
			return button.isEnabled();
		} catch (Exception e) {
			return false;
		}
	}
}
