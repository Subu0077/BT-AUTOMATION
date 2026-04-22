package ExternalWorkForce.BeeForceProducts;

import java.io.Reader;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import ExternalWorkForce.BeeForceProducts.Utilities.ConfigReader;

public class WebOnboarding extends BaseClass {
	private ConfigReader config;

	@DataProvider(name = "invalidAadharPhoneData")
	public Object[][] invalidAadharPhoneData() {
		String[] aadhars = config.getInvalidAadhars().split(",");
		String[] phones = config.getInvalidPhones().split(",");

		int size = Math.min(aadhars.length, phones.length);
		Object[][] data = new Object[size][2];

		for (int i = 0; i < size; i++) {
			data[i][0] = aadhars[i].trim();
			data[i][1] = phones[i].trim();
		}
		return data;
	}

	@DataProvider(name = "invalidLoginData")
	public Object[][] invalidLoginData() {

		String[] users = reader.getinvalidcontractorUsername().split(",");
		String[] passwords = reader.getinvalidcontractorPassword().split(",");
		int size = Math.min(users.length, passwords.length);
		Object[][] data = new Object[size][2];

		for (int i = 0; i < size; i++) {
			data[i][0] = users[i].trim();
			data[i][1] = passwords[i].trim();
		}
		return data;
	}

	@Test(dataProvider = "invalidLoginData", priority = 1)
	public void invalidLoginTest(String username, String password) {

		page.login(username, password);
		logStep("Entered invalid username and password");

		String error = page.getErrorMessageText();
		logStep("Error message displayed");

		Assert.assertFalse(error.isEmpty(),
				"Expected error message for invalid credentials: " + username + " / " + password);
	}

	@Test(priority = 2)
	public void loginapplication() throws InterruptedException {

		page.login(contractorUsername, contractorPassword);
		logStep("Login successful");

		page.navigateToWebOnboarding();
		logStep("Navigated to Web Onboarding");

		page.selectFunction("Commercial");
		logStep("Function selected");

		page.selectSubfunction("GT");
		logStep("Subfunction selected");

		page.selectdesignation("MGR Rural");
		logStep("Designation selected");

		page.selectlocation("ERNAKULAM");
		logStep("Location selected");

		page.clickProceed();
		logStep("Clicked proceed");

		page.aadharVerification("923969955341");
		logStep("Entered Aadhaar");

		page.phnoVerification("9566176442");
		logStep("Entered phone number");

		page.saveandcontinue();
		logStep("Clicked save and continue");
		if (page.isDedupeMessageDisplayed()) {

			logStep("Dedupe Failed detected");

			// Soft delete employee
			page.softDeleteEmployee("9566176442", "O-31192375");
			logStep("Employee soft deleted");

			page.closeSuccessPopup();
			logStep("closed success popup");

			// Restart onboarding process
			page.navigateToWebOnboarding();
			logStep("Navigated again to Web Onboarding");

			page.selectFunction("Commercial");
			page.selectSubfunction("GT");
			page.selectdesignation("MGR Rural");
			page.selectlocation("ERKANULAM");
			page.clickProceed();

			page.aadharVerification("923969955341");
			page.phnoVerification("9566176442");

			page.saveandcontinue();
			logStep("Restarted onboarding after soft delete");
		}

		page.webotp();
		logStep("Enter otp");
		page.waitForManualOtpEntry();
		logStep("Enter manual otp");
		page.submitweb();
		logStep("Click submit");
		page.selectBloodGroup("AB+Ve");
		logStep("Selected blood group");
		page.selectMaritalStatus("Single");
		logStep("Selected marital status");
		page.enterFatherName();
		logStep("Entered father's name");
		page.button();
		logStep("Selected button");
		page.capturePhotoWithManualAdjustment();
		logStep("captured photo");
		page.bankDetails();
		logStep("Enetered bank details");
		//page.TermsAndConditions("C:\\Users\\E539\\Downloads\\Signature.jpg");
		logStep("Accepted terms and conditions");

	}

}
