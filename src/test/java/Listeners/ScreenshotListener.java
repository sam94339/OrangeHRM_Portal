package Listeners;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.testng.ITestListener;
import org.testng.ITestResult;

import BasePackage.BaseClass;

public class ScreenshotListener implements ITestListener {

	public static final String SCREENSHOT_DIRECTORY = "target/screenshots";

	@Override
	public void onTestFailure(ITestResult result) {
		Object testInstance = result.getInstance();
		if (!(testInstance instanceof BaseClass)) {
			System.out.println("Screenshot skipped because test class does not extend BaseClass: "
					+ result.getTestClass().getName());
			return;
		}

		WebDriver driver = ((BaseClass) testInstance).getDriver();
		if (!(driver instanceof TakesScreenshot)) {
			System.out.println("Screenshot skipped because WebDriver is not available for: " + result.getName());
			return;
		}

		try {
			Path screenshotDirectory = Paths.get(SCREENSHOT_DIRECTORY);
			Files.createDirectories(screenshotDirectory);

			File sourceFile = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
			Path destinationFile = screenshotDirectory.resolve(buildScreenshotFileName(result));
			Files.copy(sourceFile.toPath(), destinationFile);
			result.setAttribute("screenshotPath", destinationFile.toString());

			System.out.println("Screenshot captured for failed test: " + destinationFile.toAbsolutePath());
		} catch (IOException e) {
			System.out.println("Unable to save screenshot for failed test '" + result.getName() + "': " + e.getMessage());
		} catch (Exception e) {
			System.out.println("Unable to capture screenshot for failed test '" + result.getName() + "': " + e.getMessage());
		}
	}

	private String buildScreenshotFileName(ITestResult result) {
		String timestamp = new SimpleDateFormat("yyyyMMdd_HHmmss_SSS").format(new Date());
		String className = result.getTestClass().getRealClass().getSimpleName();
		String methodName = result.getMethod().getMethodName();
		long threadId = Thread.currentThread().getId();
		return className + "_" + methodName + "_" + timestamp + "_thread-" + threadId + ".png";
	}
}
