package ExternalWorkForce.BeeForceProducts;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class SelfOnboarding extends BaseClass {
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

		self.login(username, password);

		String error = self.getErrorMessageText();
		Assert.assertFalse(error.isEmpty(),
				"Expected error message for invalid credentials: " + username + " / " + password);
	}

	@Test(priority = 2)
	public void loginapplication() throws Exception {

		String mobileNumber = "9566176442";

		self.login(contractorUsername, contractorPassword);
        logStep("self login successfull");
		self.SelfOnboarding();
         
		self.selectFunction("Commercial");
		self.selectSubfunction("GT");
		self.selectdesignation("MGR Rural");
		self.selectlocation("ERNAKULAM");

		self.clickDownloadTemplate();

		String filePath = self.getDownloadedExcelPath("D:\\Downloads", "Self_Onboarding_Template");

		ExcelUtils.fillExcelData(filePath);

		self.uploadExcel(filePath);
		self.uploadTheTemplate();

		String status = self.getUploadStatus();
		System.out.println("Upload Status: " + status);

		Assert.assertTrue(status.contains("Completed"), "❌ Upload failed. Status: " + status);

		logStep("✅ Upload successful");
//		self.selfDashboard("9566176442");
//		self.clickEmpID();
	}

	@Test(priority = 3)
	public void selfLoginApplication() throws InterruptedException {
		self.loginWithManualPassword("9566176442");
		self.webotp();
		logStep("Enter otp");
		self.waitForManualOtpEntry();
		logStep("Enter manual otp");
		self.submitweb();
		logStep("Click submit");
		self.selectBloodGroup("AB+Ve");
		logStep("Selected blood group");
		self.selectMaritalStatus("Single");
		logStep("Selected marital status");
		self.enterFatherName();
		logStep("Entered father's name");
		self.button();
		logStep("Selected button");
		self.capturePhotoWithManualAdjustment();
		logStep("captured photo");
		self.bankDetails();
		logStep("Enetered bank details");
		self.TermsAndConditions("C:\\Users\\E539\\Downloads\\Signature.jpg");
		logStep("Accepted terms and conditions");

	}
}
