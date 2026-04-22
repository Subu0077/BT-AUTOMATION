package ExternalWorkForce.BeeForceProducts;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import ExternalWorkForce.BeeForceProducts.CHRMS.CHRMSHome;

public class Core extends BaseClass {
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

		String error = page.getErrorMessageText();
		Assert.assertFalse(error.isEmpty(),
				"Expected error message for invalid credentials: " + username + " / " + password);
	}

	@Test(priority = 2)
	public void loginapplication() throws Exception {
		page.login(contractorUsername, contractorPassword);
		CHRMSHome crm = new CHRMSHome(getDriver());
		crm.coresearch();
		crm.datamanagementsearch();
		crm.employeemanagementsearch();
		crm.employeeSearch("Select All");
		crm.reportssearch();
		crm.employeefulllistsearch();
		crm.employeeFullListStatusSearch("Select All", "Date of Joining", "17-03-2026", "17-03-2026");
		crm.refreshUntilCompletedAndDownloadFirstRow();
		String path = "D:\\Downloads";

		ExcelUtils.verifyExcel(path, "Sana Harshitha", "MGR1004621", "31-03-2004");
//	    page1.userprofilelist();
//	    page1.fieldwiseupdate();
//	    page1.fieldwiseuploadsearch();
//	    page1.fieldwiseupdatesearch();
//	    page1.fieldchangeapprovalsearch();

	}
}
