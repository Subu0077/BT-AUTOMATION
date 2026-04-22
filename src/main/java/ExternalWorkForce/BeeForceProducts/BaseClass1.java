package ExternalWorkForce.BeeForceProducts;

import java.io.IOException;
import java.lang.reflect.Method;
import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.ITestResult;
import org.testng.annotations.*;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;

import ExternalWorkForce.BeeForceProducts.Utilities.*;
import ExternalWorkForce.BeeForceProducts.Onboarding.onboardingDataEntry;
import io.github.bonigarcia.wdm.WebDriverManager;

public class BaseClass1 {

	private ThreadLocal<WebDriver> threadLocalDriver = new ThreadLocal<>();

	protected WebDriverWait wait1;
	protected Actions actions1;

	protected static ExtentReports extent;
	protected static ThreadLocal<ExtentTest> test = new ThreadLocal<>();

	protected static ConfigReader reader = new ConfigReader();

	static String contractorUsername = reader.getcontractorUsername();
	static String contractorPassword = reader.getcontractorPassword();
	static String url = reader.geturl();

	protected onboardingDataEntry onboardingDataEntry;

	@BeforeSuite
	public void setupReport() {
		extent = ExtentManager.getInstance();
	}

	public WebDriver initializeDriver() throws IOException {

		String browser = reader.getBrowser();
		WebDriver driver = null;

		if (browser.equalsIgnoreCase("chrome")) {
			ChromeOptions options = new ChromeOptions();
			options.addArguments("start-maximized");

			Map<String, Object> prefs = new HashMap<>();
			prefs.put("download.default_directory", "D:\\Downloads");
			options.setExperimentalOption("prefs", prefs);

			WebDriverManager.chromedriver().setup();
			driver = new ChromeDriver(options);

		} else {
			WebDriverManager.firefoxdriver().setup();
			driver = new FirefoxDriver();
		}

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		return driver;
	}

	@BeforeMethod
	public void setUp(Method method) throws IOException {

		WebDriver driver = initializeDriver();
		threadLocalDriver.set(driver);

		getDriver().get(url);

		// ✅ FIXED
		onboardingDataEntry = new onboardingDataEntry(getDriver());

		wait1 = new WebDriverWait(getDriver(), Duration.ofSeconds(15));
		actions1 = new Actions(getDriver());

		ExtentTest extentTest = extent.createTest(method.getName());
		test.set(extentTest);
	}

	public WebDriver getDriver() {
		return threadLocalDriver.get();
	}

	public void logStep(String message) {
		try {
			String path = ScreenshotUtil.captureScreenshot(getDriver(), message);
			test.get().info(message).addScreenCaptureFromPath(path);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	@AfterMethod
	public void tearDown(ITestResult result) {

		try {
			if (getDriver() != null) {
				String screenshotPath = ScreenshotUtil.captureScreenshot(getDriver(), result.getName());

				if (result.getStatus() == ITestResult.FAILURE) {
					test.get().fail(result.getThrowable()).addScreenCaptureFromPath(screenshotPath);
				} else {
					test.get().pass("Test Passed").addScreenCaptureFromPath(screenshotPath);
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
		}

		WebDriver driver = getDriver();
		if (driver != null) {
			//driver.quit();
			threadLocalDriver.remove();
		}
	}

	@AfterSuite
	public void flushReport() {
		extent.flush();
	}
}