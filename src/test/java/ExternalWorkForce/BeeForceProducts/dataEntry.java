package ExternalWorkForce.BeeForceProducts;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import ExternalWorkForce.BeeForceProducts.Utilities.ConfigReader;

public class dataEntry extends BaseClass1 {

	private ConfigReader config = new ConfigReader(); // ✅ FIXED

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

//    @Test(dataProvider = "invalidLoginData", priority = 1)
//    public void invalidLoginTest(String username, String password) {
//
//        onboardingDataEntry.login(username, password);
//        logStep("Entered invalid username and password");
//
//        String error = onboardingDataEntry.getErrorMessageText();
//        logStep("Error message displayed");
//
//        Assert.assertFalse(error.isEmpty(),
//                "Expected error message for invalid credentials");
//    }

	@Test(priority = 2)
	public void loginapplication() {

		onboardingDataEntry.login(contractorUsername, contractorPassword);
		logStep("Login successful");

		onboardingDataEntry.navigateToWebOnboarding();
		onboardingDataEntry.clickEmpID();

		onboardingDataEntry.basicDetails();
		onboardingDataEntry.fillSalaryDetails();
		onboardingDataEntry.fillManagerDetails();
		onboardingDataEntry.fillProfessionalDetails();
		onboardingDataEntry.fillDriverLicenseDetails();
		onboardingDataEntry.fillNomineePfDetails();
		onboardingDataEntry.fillNomineeWagesDetails();
		onboardingDataEntry.fillNomineeGratuityDetails();
		onboardingDataEntry.fillNomineeEsiDetails();
		onboardingDataEntry.fillUanNumberDetails();
		onboardingDataEntry.fillComplianceDetails();
//        onboardingDataEntry.scrollToFInalSaveButton();

		logStep("Full onboarding flow completed");
	}
}