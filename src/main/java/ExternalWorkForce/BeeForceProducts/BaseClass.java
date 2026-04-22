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
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;

import ExternalWorkForce.BeeForceProducts.Onboarding.selfOnboardingDataEntry;
import ExternalWorkForce.BeeForceProducts.Utilities.ConfigReader;
import ExternalWorkForce.BeeForceProducts.Utilities.ExtentManager;
import ExternalWorkForce.BeeForceProducts.Utilities.ScreenshotUtil;
import io.github.bonigarcia.wdm.WebDriverManager;

public class BaseClass {

	// ThreadLocal WebDriver for parallel execution
	private ThreadLocal<WebDriver> threadLocalDriver = new ThreadLocal<>();

	protected WebDriverWait wait1;
	protected Actions actions1;

	// ************ EXTENT REPORT VARIABLES (NEW) ************
	protected static ExtentReports extent;
	protected static ThreadLocal<ExtentTest> test = new ThreadLocal<>();

	// Config Reader
	protected static ConfigReader reader = new ConfigReader();

	// Config values
	static String contractorUsername;
	static String contractorPassword;
	static String url;
	static boolean loginWithCaptcha;

	static {
		contractorUsername = reader.getcontractorUsername();
		contractorPassword = reader.getcontractorPassword();
		url = reader.geturl();
		loginWithCaptcha = reader.loginWithCaptchaCode();
	}

	protected LandingPage page;
	protected selfOnboardingDataEntry self;

	public void logStep(String message) {

		try {

			String path = ScreenshotUtil.captureScreenshot(getDriver(), message);

			test.get().info(message).addScreenCaptureFromPath(path);

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	@BeforeSuite
	public void setupReport() {
		extent = ExtentManager.getInstance();
	}

	// ************ DRIVER INITIALIZATION ************
	public WebDriver IntializeDriver() throws IOException {

		String BrName = reader.getBrowser();
		WebDriver driver = null;

		if (BrName.equalsIgnoreCase("chrome")) {

			ChromeOptions options = new ChromeOptions();
			options.addArguments("start-maximized");

			Map<String, Object> prefs = new HashMap<>();
			prefs.put("download.default_directory", "D:\\Downloads");
			prefs.put("profile.default_content_settings.popups", 0);
			prefs.put("download.prompt_for_download", "false");

			options.setExperimentalOption("prefs", prefs);

			WebDriverManager.chromedriver().setup();
			driver = new ChromeDriver(options);

		} else if (BrName.equalsIgnoreCase("firefox")) {

			WebDriverManager.firefoxdriver().setup();
			driver = new FirefoxDriver();
		}

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();

		return driver;
	}

	// ************ BEFORE EACH TEST ************
	@BeforeMethod
	public void setUp(Method method) throws IOException {

		WebDriver driver = IntializeDriver();
		threadLocalDriver.set(driver);

		getDriver().get(url);

		page = new LandingPage(getDriver());
		self = new selfOnboardingDataEntry(getDriver());

		// ************ CREATE EXTENT TEST (NEW) ************
		ExtentTest extentTest = extent.createTest(method.getName());
		test.set(extentTest);
	}

	// ************ GET DRIVER ************
	public WebDriver getDriver() {
		return threadLocalDriver.get();
	}

	// ************ AFTER EACH TEST ************
	@AfterMethod
	public void tearDown(ITestResult result) {

		String screenshotPath = ScreenshotUtil.captureScreenshot(getDriver(), result.getName());

		try {

			if (result.getStatus() == ITestResult.FAILURE) {

				test.get().fail(result.getThrowable()).addScreenCaptureFromPath(screenshotPath);

			} else if (result.getStatus() == ITestResult.SUCCESS) {

				test.get().pass("Test Passed").addScreenCaptureFromPath(screenshotPath);

			} else if (result.getStatus() == ITestResult.SKIP) {

				test.get().skip("Test Skipped").addScreenCaptureFromPath(screenshotPath);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		WebDriver driver = getDriver();

		if (driver != null) {
			driver.quit();
			threadLocalDriver.remove();
		}
	}

	// ************ FLUSH EXTENT REPORT (NEW) ************
	@AfterSuite
	public void flushReport() {
		extent.flush();
	}
}