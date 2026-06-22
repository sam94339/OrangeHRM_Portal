package Listeners;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Date;
import java.util.List;

import org.testng.IReporter;
import org.testng.ISuite;
import org.testng.ISuiteResult;
import org.testng.ITestContext;
import org.testng.ITestResult;
import org.testng.xml.XmlSuite;

public class ExternalHtmlReportListener implements IReporter {

	private static final String REPORT_DIRECTORY = "target/external-html-report";
	private static final String REPORT_FILE_NAME = "orangehrm-test-report.html";

	@Override
	public void generateReport(List<XmlSuite> xmlSuites, List<ISuite> suites, String outputDirectory) {
		try {
			Path reportDirectory = Paths.get(REPORT_DIRECTORY);
			Files.createDirectories(reportDirectory);
			Path reportFile = reportDirectory.resolve(REPORT_FILE_NAME);
			Files.write(reportFile, buildReportHtml(suites).getBytes(StandardCharsets.UTF_8));
			System.out.println("External HTML test report generated: " + reportFile.toAbsolutePath());
		} catch (IOException e) {
			System.out.println("Unable to generate external HTML test report: " + e.getMessage());
		}
	}

	private String buildReportHtml(List<ISuite> suites) {
		List<ITestResult> passedTests = new ArrayList<ITestResult>();
		List<ITestResult> failedTests = new ArrayList<ITestResult>();
		List<ITestResult> skippedTests = new ArrayList<ITestResult>();

		for (ISuite suite : suites) {
			for (ISuiteResult suiteResult : suite.getResults().values()) {
				ITestContext context = suiteResult.getTestContext();
				passedTests.addAll(context.getPassedTests().getAllResults());
				failedTests.addAll(context.getFailedTests().getAllResults());
				skippedTests.addAll(context.getSkippedTests().getAllResults());
			}
		}

		sortResults(passedTests);
		sortResults(failedTests);
		sortResults(skippedTests);

		int total = passedTests.size() + failedTests.size() + skippedTests.size();
		String generatedAt = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date());

		StringBuilder html = new StringBuilder();
		html.append("<!DOCTYPE html><html lang=\"en\"><head><meta charset=\"UTF-8\">");
		html.append("<meta name=\"viewport\" content=\"width=device-width, initial-scale=1.0\">");
		html.append("<title>OrangeHRM Test Report</title>");
		html.append("<style>");
		html.append("body{font-family:Arial,sans-serif;margin:0;background:#f5f7fb;color:#1f2937;}");
		html.append("header{background:#111827;color:#fff;padding:24px 32px;}");
		html.append("main{padding:24px 32px;}");
		html.append(".summary{display:grid;grid-template-columns:repeat(4,minmax(130px,1fr));gap:16px;margin-bottom:24px;}");
		html.append(".card{background:#fff;border:1px solid #e5e7eb;border-radius:8px;padding:16px;}");
		html.append(".card .label{font-size:13px;color:#6b7280;}.card .value{font-size:30px;font-weight:700;margin-top:8px;}");
		html.append("table{width:100%;border-collapse:collapse;background:#fff;border:1px solid #e5e7eb;border-radius:8px;overflow:hidden;}");
		html.append("th,td{text-align:left;padding:12px;border-bottom:1px solid #e5e7eb;font-size:14px;vertical-align:top;}");
		html.append("th{background:#f9fafb;color:#374151;}tr:last-child td{border-bottom:none;}");
		html.append(".badge{display:inline-block;border-radius:999px;padding:4px 10px;font-weight:700;font-size:12px;}");
		html.append(".PASS{background:#dcfce7;color:#166534;}.FAIL{background:#fee2e2;color:#991b1b;}.SKIP{background:#fef3c7;color:#92400e;}");
		html.append(".error{max-width:420px;white-space:pre-wrap;color:#7f1d1d;}a{color:#2563eb;text-decoration:none;}a:hover{text-decoration:underline;}");
		html.append("@media(max-width:800px){.summary{grid-template-columns:1fr;}main,header{padding:18px;}table{display:block;overflow-x:auto;}}");
		html.append("</style></head><body>");
		html.append("<header><h1>OrangeHRM Test Report</h1><p>Generated: ").append(escape(generatedAt)).append("</p></header>");
		html.append("<main>");
		appendSummary(html, total, passedTests.size(), failedTests.size(), skippedTests.size());
		html.append("<section class=\"card\"><h2>Test Results</h2><table>");
		html.append("<thead><tr><th>Status</th><th>Suite</th><th>Class</th><th>Method</th><th>Duration</th><th>Error</th><th>Screenshot</th></tr></thead><tbody>");
		appendRows(html, failedTests, "FAIL");
		appendRows(html, skippedTests, "SKIP");
		appendRows(html, passedTests, "PASS");
		html.append("</tbody></table></section></main></body></html>");
		return html.toString();
	}

	private void appendSummary(StringBuilder html, int total, int passed, int failed, int skipped) {
		html.append("<section class=\"summary\">");
		appendSummaryCard(html, "Total", total);
		appendSummaryCard(html, "Passed", passed);
		appendSummaryCard(html, "Failed", failed);
		appendSummaryCard(html, "Skipped", skipped);
		html.append("</section>");
	}

	private void appendSummaryCard(StringBuilder html, String label, int value) {
		html.append("<div class=\"card\"><div class=\"label\">").append(escape(label)).append("</div>");
		html.append("<div class=\"value\">").append(value).append("</div></div>");
	}

	private void appendRows(StringBuilder html, Collection<ITestResult> results, String status) {
		for (ITestResult result : results) {
			html.append("<tr>");
			html.append("<td><span class=\"badge ").append(status).append("\">").append(status).append("</span></td>");
			html.append("<td>").append(escape(result.getTestContext().getName())).append("</td>");
			html.append("<td>").append(escape(result.getTestClass().getName())).append("</td>");
			html.append("<td>").append(escape(result.getMethod().getMethodName())).append("</td>");
			html.append("<td>").append(formatDuration(result)).append("</td>");
			html.append("<td class=\"error\">").append(escape(getErrorMessage(result))).append("</td>");
			html.append("<td>").append(buildScreenshotLink(result)).append("</td>");
			html.append("</tr>");
		}
	}

	private void sortResults(List<ITestResult> results) {
		results.sort(Comparator.comparingLong(ITestResult::getStartMillis));
	}

	private String formatDuration(ITestResult result) {
		long duration = Math.max(0, result.getEndMillis() - result.getStartMillis());
		return duration + " ms";
	}

	private String getErrorMessage(ITestResult result) {
		Throwable throwable = result.getThrowable();
		return throwable == null ? "" : throwable.getClass().getSimpleName() + ": " + throwable.getMessage();
	}

	private String buildScreenshotLink(ITestResult result) {
		Object screenshotPath = result.getAttribute("screenshotPath");
		if (screenshotPath == null) {
			return "";
		}
		Path reportDirectory = Paths.get(REPORT_DIRECTORY).toAbsolutePath().normalize();
		Path screenshot = Paths.get(String.valueOf(screenshotPath)).toAbsolutePath().normalize();
		String relativePath = reportDirectory.relativize(screenshot).toString().replace('\\', '/');
		return "<a href=\"" + escape(relativePath) + "\">View screenshot</a>";
	}

	private String escape(String value) {
		if (value == null) {
			return "";
		}
		return value.replace("&", "&amp;")
				.replace("<", "&lt;")
				.replace(">", "&gt;")
				.replace("\"", "&quot;")
				.replace("'", "&#39;");
	}
}
