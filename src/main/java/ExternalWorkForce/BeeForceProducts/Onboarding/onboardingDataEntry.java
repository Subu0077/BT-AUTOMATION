package ExternalWorkForce.BeeForceProducts.Onboarding;

import java.io.File;
import java.time.Duration;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
public class onboardingDataEntry {

    WebDriver driver;
    WebDriverWait wait;
    Actions actions;
    public onboardingDataEntry(WebDriver driver) {

        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(60));
        this.actions = new Actions(driver);

        PageFactory.initElements(driver, this);
    }
    @FindBy(xpath = "//div[text()='Bad credentials']")
    private WebElement errormessage;

    // Login Elements
    @FindBy(id = "username")
    private WebElement username;

    @FindBy(name = "password")
    private WebElement password;

    @FindBy(xpath = "//button[text()='Login']")
    private WebElement login;

    // Navigation
    @FindBy(xpath = "(//*[name()='svg' and @data-testid='ExpandMoreIcon'])[2]")
    WebElement onboarding;

    @FindBy(xpath = "(//p[text()='Pending with Vendor'])[1]")
    private WebElement pendingwithvendor;

    @FindBy(xpath = "(//button[text()='Save Draft'])[1]")
    private WebElement saveDraft;
    
    @FindBy(xpath="(//p[text()='ASM Name']/following::div[@role='combobox'])[1]")
    private WebElement managerDropdown1;

    @FindBy(xpath="(//p[text()='GSM Name']/following::div[@role='combobox'])[1]")
    private WebElement managerDropdown2;

    @FindBy(xpath="(//p[text()='STL Name']/following::div[@role='combobox'])[1]")
    private WebElement managerDropdown3;
    
    @FindBy(xpath = "(//p[text()='STL ID']/following::div[@role='combobox'])[1]")
    private WebElement stlid;
    @FindBy(xpath="(//button[@type='button' and text()='Save Draft'])[2]")
    private WebElement savemanagerDetailsButton;
    
    @FindBy(xpath="//input[@type='text' and @placeholder='Enter Designation']")
    private WebElement professionalDetails;
    
    @FindBy(xpath = "//input[@placeholder='Enter EMP_MARKET_AREA_ID']")
    private WebElement marketID;
    
    @FindBy(xpath ="//input[@placeholder='Enter Vendor Resource Code']")
    private WebElement vendorResourceCode;
    
    @FindBy(xpath = "(//p[text()='Vendor Resources Highest Qualification']/following::div[@role='combobox'])[1]")
    private WebElement highestQualificationDropdown;
    
    @FindBy(xpath="//p[text()='EMP_MARKET_AREA_START_DATE']/following::input[@placeholder='EMP_MARKET_AREA_START_DATE']")
    private WebElement marketAreaStartDate;
    
    @FindBy(xpath="//p[text()='EMP_MARKET_AREA_END_DATE']/following::input[@placeholder='EMP_MARKET_AREA_END_DATE']")
    private WebElement marketAreaEndDate;
    
    @FindBy(xpath="(//button[@type='button' and text()='Save Draft'])[3]")
    private WebElement saveprofessionalDetailsButton;
    
    @FindBy(xpath = "//p[text()='Driverse License Number']/following::input[@placeholder='Enter Driverse License Number']")
    private WebElement driverLicenseNumber;
    
    @FindBy(xpath="//p[text()='Drivers License Expiry Date']/following::input[@placeholder='Drivers License Expiry Date']")
    private WebElement driverLicenseExpiryDate;
    
//    @FindBy(xpath="//input[@type='file']")
//    private WebElement driverFileUploadInput;
    
    @FindBy(xpath = "(//p[text()='Nominee Name']/following::input[@placeholder='Enter Nominee Name'])[1]")
    private WebElement pfNomineeInput;
    
    @FindBy(xpath = "(//p[text()='Nominee Relation']/following::div[@role='combobox'])[1]")
    private WebElement pfNomineeRelationDropdown;
    
    @FindBy(xpath="(//p[text()='Nominee DOB']/following::input[@placeholder='Nominee DOB'])[1]")
    private WebElement pfNomineeDobInput;
    
    @FindBy(xpath="(//p[text()='DOJ']/following::input[@type='date'])[1]")
     private WebElement dojInput;
    
    @FindBy(xpath="(//p[text()='% Share']/following::input[@placeholder='Enter % Share'])[1]")
    private WebElement pfNomineeShareInput;
    
    @FindBy(xpath="//p[text()='Nominee Mobile']/following::input[@placeholder='Enter Nominee Mobile']")
    private WebElement pfNomineeMobileInput;
    
    @FindBy(xpath="(//button[text()='Save Draft'])[5]")
    private WebElement savepfNomineeDetailsButton;
    
    @FindBy(xpath="(//p[text()='Nominee Name']/following::input[@placeholder='Enter Nominee Name'])[2]")
    private WebElement wagesNomineeName;
    
    @FindBy(xpath = "(//p[text()='Nominee Relation']/following::div[@role='combobox'])[2]")
    private WebElement wagesNomineeRealtionDropdown;
    
    @FindBy(xpath="(//p[text()='DOJ']/following::input[@type='date'])[6]")
    private WebElement wagesDobInput;
    
    @FindBy(xpath ="(//p[text()='% Share']/following::input[@placeholder='Enter % Share'])[2]")
    private WebElement wagesNomineeShareInput;
    
    @FindBy(xpath="(//button[text()='Save Draft'])[6]")
    private WebElement saveWagesNomineeDetailsButton;
    
    @FindBy(xpath="(//p[text()='Nominee Name']/following::input[@placeholder='Enter Nominee Name'])[3]")
    private WebElement gratuityNomineeName;
    
    @FindBy(xpath = "(//p[text()='Nominee Relation']/following::div[@role='combobox'])[3]")
    private WebElement nomineeRelationOption;
    
    @FindBy(xpath="(//p[text()='Nominee Name']/following::input[@placeholder='Enter Nominee Name'])[4]")
    private WebElement esiNomineeName;
    
    @FindBy(xpath="(//p[text()='Nominee Relation']/following::div[@role='combobox' ])[4]")
    private WebElement esiNomineeRelationDropdown;
    
    @FindBy(xpath="//p[text()='PF Number']/following::input[@placeholder='Enter PF Number']")
    private WebElement compliancePfNumberInput;
    
    @FindBy(xpath="//p[text()='Vendor Resource Compensation Policy Number']/following::input[@placeholder='Enter Vendor Resource Compensation Policy Number']")
    private WebElement complianceVrcNumberInput;
    
    @FindBy(xpath = "//p[text()='ESI Number']/following::input[@placeholder='Enter ESI Number']")
    private WebElement complianceEsiNumberInput;
    
    @FindBy(xpath="(//p[text()='ECP Applicability']/following::div[@role='combobox' ])[1]")
    private WebElement ecpApplicableDropdown;
    
    @FindBy(xpath = "(//p[text()='ESI Applicability']/following::div[@role='combobox' ])[1]")
    private WebElement esiApplicableDropdown;
    
    @FindBy(xpath ="//p[text()='UAN Number']/following::input[@placeholder='Enter UAN Number']")
    private WebElement uanNumberInput;
    
    @FindBy(xpath = "(//button[text()='Save Draft'])[10]")
    private WebElement saveUanDetailsButton;
    
    @FindBy(xpath="//button[@type='button' and text()='Final Save']")
    private WebElement finalSaveButton;
  

    public void login(String user, String pass) {

        wait.until(ExpectedConditions.visibilityOf(username)).clear();
        username.sendKeys(user);

        password.clear();
        password.sendKeys(pass);

        login.click();
    }
    public void clearLoginFields() {
	    wait.until(ExpectedConditions.visibilityOf(username));
	    username.clear();
	    password.clear();
	}
    public String getErrorMessageText() {
	    try {
	        WebDriverWait shortWait = new WebDriverWait(driver, Duration.ofSeconds(10));
	        return shortWait.until(ExpectedConditions.visibilityOf(errormessage)).getText();
	    } catch (Exception e) {
	        return "";
	    }
	}

   

    public void navigateToWebOnboarding() {

        wait.until(ExpectedConditions.elementToBeClickable(onboarding)).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//p[contains(text(),'Dashboard')]"))).click();

        WebElement searchBox = wait.until(
                ExpectedConditions.elementToBeClickable(By.id("filterSearch")));

        searchBox.clear();
        searchBox.sendKeys("6305538184");

        driver.findElement(By.xpath("//button[text()='Filter']")).click();

        wait.until(ExpectedConditions.elementToBeClickable(pendingwithvendor)).click();
    }


    public void clickEmpID() {

        WebElement emp = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//table//tr//td[p[text()='O-31192372"
                		+ "']]")));

        actions.moveToElement(emp).click().perform();

        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//input[@placeholder='Enter FIXED_BASIC']")));
    }
    public void basicDetails() {
    	LocalDate now = LocalDate.now();
    	DateTimeFormatter todayDate = DateTimeFormatter.ofPattern("MM-dd-yyyy");
    	String format = now.format(todayDate);
    	wait.until(ExpectedConditions.elementToBeClickable(dojInput)).sendKeys(format);
	}

    //  COMMON METHOD FOR INPUT 

    public void enterValue(String placeholder, String value) {

        WebElement field = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//input[@placeholder='Enter " + placeholder + "']")));

        field.click();
        field.sendKeys(Keys.CONTROL + "a");
        field.sendKeys(Keys.DELETE);
        field.sendKeys(value);
        field.sendKeys(Keys.TAB);
    }
    public void fillSalaryDetails() {

        enterValue("FIXED_BASIC", "777");
        enterValue("FIXED_HRA", "354");
        enterValue("FIXED_CONVEYANCE_ALLOWANCE", "123");
        enterValue("FIXED_MEDICAL_REIMBURSEMENT", "231");
        enterValue("FIXED_SUPPLEMENTARY_OR_OTHER_ALLOWANCE", "354");
        enterValue("FIXED_GROSS", "1");
        enterValue("FIXED_PF", "23");
        enterValue("FIXED_ESIC", "23");
        enterValue("FIXED_PT", "14");
        enterValue("FIXED_NTH", "78");
        enterValue("FIXED_EMPLOYER_PF", "908");
        enterValue("FIXED_EMPLOYER_ESIC", "908");
        enterValue("FIXED_STATUTORY_BONUS", "113");
        enterValue("FIXED_INSURANCE", "709");
        enterValue("FIXED_GPA", "709");
        enterValue("FIXED_GRATUITY", "111");
        enterValue("FIXED_CTC", "709");

        wait.until(ExpectedConditions.elementToBeClickable(saveDraft)).click();
    }
    public void scrollToManagerSection() {

        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].scrollIntoView(true);", managerDropdown1);

        System.out.println("Scrolled to manager section");
    }
    public void selectManagerValue(WebElement dropdown, String value) {

        wait.until(ExpectedConditions.elementToBeClickable(dropdown)).click();

        WebElement option = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//ul[@role='listbox']//li[normalize-space()='" + value + "']")));

        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", option);

        wait.until(ExpectedConditions.elementToBeClickable(option));

        option.click();

        dropdown.sendKeys(Keys.TAB);

        System.out.println(value + " selected");
    }
    public void fillManagerDetails() {

        scrollToManagerSection();

        selectManagerValue(managerDropdown1, "NA");
        selectManagerValue(managerDropdown2, "Gaurav Sharma");
        selectManagerValue(managerDropdown3, "NA");
        wait.until(ExpectedConditions.elementToBeClickable(stlid)).click();
        WebElement option = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//ul[@role='listbox']//li[normalize-space()='NA']")));

        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", option);

        option.click();

        System.out.println("Manager details filled successfully");

        wait.until(ExpectedConditions.elementToBeClickable(savemanagerDetailsButton)).click();
    }
    public void scrollToProfessionalSection() {
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", professionalDetails);
    }
    public void selectDropdownValue(WebElement dropdown, String value) {
        wait.until(ExpectedConditions.elementToBeClickable(dropdown)).click();
        WebElement option = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//ul[@role='listbox']//li[normalize-space()='" + value + "']")));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", option);
        option.click();
        dropdown.sendKeys(Keys.TAB);
    }

    public void fillProfessionalDetails() {
        scrollToProfessionalSection();

        WebElement prof = wait.until(ExpectedConditions.elementToBeClickable(professionalDetails));
        prof.click();
        prof.sendKeys(Keys.chord(Keys.CONTROL, "a"), Keys.DELETE, "Software Engineer");

        WebElement market = wait.until(ExpectedConditions.elementToBeClickable(marketID));
        market.click();
        market.sendKeys(Keys.chord(Keys.CONTROL, "a"), Keys.DELETE, "AREA001");

        WebElement vendor = wait.until(ExpectedConditions.elementToBeClickable(vendorResourceCode));
        vendor.click();
        vendor.sendKeys(Keys.chord(Keys.CONTROL, "a"), Keys.DELETE, "VRC12345");

        selectDropdownValue(highestQualificationDropdown, "Graduate");

        LocalDate futureDate = LocalDate.now().plusDays(3);
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MM-dd-yyyy");
        String dateToEnter = futureDate.format(formatter);

        WebElement dateField = wait.until(ExpectedConditions.elementToBeClickable(marketAreaStartDate));
        dateField.click();
        dateField.sendKeys(Keys.chord(Keys.CONTROL, "a"), Keys.DELETE, dateToEnter);
        LocalDate futureEnd = LocalDate.now().plusDays(6);
        DateTimeFormatter exp = DateTimeFormatter.ofPattern("MM-dd-yyyy");
        String dateToEnd = futureEnd.format(exp);
        WebElement dateEndField = wait.until(ExpectedConditions.elementToBeClickable(marketAreaEndDate));   
        dateEndField.click();
        dateEndField.sendKeys(Keys.chord(Keys.CONTROL,"a"),Keys.DELETE,dateToEnd);

        wait.until(ExpectedConditions.elementToBeClickable(saveprofessionalDetailsButton)).click();
    }
    public void scrollToDriverLicenseSection() {
    	((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", driverLicenseNumber);	
	}
    public void fillDriverLicenseDetails() {
   scrollToDriverLicenseSection();
WebElement driverlicense = wait.until(ExpectedConditions.elementToBeClickable(driverLicenseNumber));
driverlicense.click();
driverlicense.sendKeys(Keys.chord(Keys.CONTROL,"a"),Keys.DELETE,"DL1234567890");
LocalDate futureDate = LocalDate.now().plusDays(3);
DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MM-dd-yyyy");
String dateToEnter = futureDate.format(formatter);
WebElement datefield = wait.until(ExpectedConditions.elementToBeClickable(driverLicenseExpiryDate));
datefield.click();
datefield.sendKeys(Keys.chord(Keys.CONTROL, "a"), Keys.DELETE, dateToEnter);
	}
    public void scrollTOPfNominee() {
    	((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", pfNomineeInput);	
	}
    public void fillNomineePfDetails() {
    scrollTOPfNominee();
    WebElement nomineepf = wait.until(ExpectedConditions.elementToBeClickable(pfNomineeInput));
    nomineepf.click();
    nomineepf.sendKeys(Keys.chord(Keys.CONTROL,"a"),Keys.DELETE,"Kalaivani");
    selectDropdownValue(pfNomineeRelationDropdown, "Daughter");
    LocalDate futureDate = LocalDate.now().plusDays(5);
    DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MM-dd-yyyy");
    String dateToEnter = futureDate.format(formatter);
    WebElement dob = wait.until(ExpectedConditions.elementToBeClickable(pfNomineeDobInput));
    dob.click();
    dob.sendKeys(Keys.chord(Keys.CONTROL, "a"), Keys.DELETE, dateToEnter);
    WebElement share = wait.until(ExpectedConditions.elementToBeClickable(pfNomineeShareInput));
    share.click();
    share.sendKeys(Keys.chord(Keys.CONTROL, "a"), Keys.DELETE, "1");
    WebElement pfMobile = wait.until(ExpectedConditions.elementToBeClickable(pfNomineeMobileInput));
    pfMobile.click();
    pfMobile.sendKeys(Keys.chord(Keys.CONTROL, "a"), Keys.DELETE, "9876543210");
    wait.until(ExpectedConditions.elementToBeClickable(savepfNomineeDetailsButton)).click();
	}
    public void scrollToWagesNominee() {
    ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", wagesNomineeName);
	}
	public void fillNomineeWagesDetails() {
		scrollToWagesNominee();
		WebElement nomineepf = wait.until(ExpectedConditions.elementToBeClickable(wagesNomineeName));
	    nomineepf.click();
	    nomineepf.sendKeys(Keys.chord(Keys.CONTROL,"a"),Keys.DELETE,"Manoj");
	    selectDropdownValue(wagesNomineeRealtionDropdown, "Father");
	    LocalDate futureDate = LocalDate.now().plusDays(7);
	    DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MM-dd-yyyy");
	    String dateToEnter = futureDate.format(formatter);
	    WebElement dob = wait.until(ExpectedConditions.elementToBeClickable(wagesDobInput));
	    dob.click();
	    dob.sendKeys(Keys.chord(Keys.CONTROL, "a"), Keys.DELETE, dateToEnter);
	    WebElement share = wait.until(ExpectedConditions.elementToBeClickable(wagesNomineeShareInput));
	    share.click();
	    share.sendKeys(Keys.chord(Keys.CONTROL, "a"), Keys.DELETE, "2");
	    wait.until(ExpectedConditions.elementToBeClickable(saveWagesNomineeDetailsButton)).click();
		
	}
//    public void uploadDriverLicenseFile(String filePath) {
//        // Step 1: Verify the file exists
//        File file = new File(filePath);
//        if (!file.exists()) {
//            throw new RuntimeException("File not found: " + filePath);
//        }
//
//        // Step 2: Scroll to the file input field
//        ((JavascriptExecutor) driver).executeScript(
//                "arguments[0].scrollIntoView(true);", driverFileUploadInput);
//
//        // Step 3: Make the input visible if it's hidden
//        ((JavascriptExecutor) driver).executeScript(
//                "arguments[0].style.display='block';", driverFileUploadInput);
//
//        // Step 4: Send the absolute file path to the input
//        driverFileUploadInput.sendKeys(file.getAbsolutePath());
//
//        System.out.println("File uploaded successfully: " + file.getAbsolutePath());
//    }
   
    public void scrollToNomineeGratuity() {
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", gratuityNomineeName);
    }

    public void fillNomineeGratuityDetails() {
        scrollToNomineeGratuity();
        WebElement nomineeName = wait.until(ExpectedConditions.elementToBeClickable(gratuityNomineeName));
        nomineeName.click();
        nomineeName.sendKeys(Keys.chord(Keys.CONTROL, "a"), Keys.DELETE, "Ananthi");

       selectDropdownValue(nomineeRelationOption, "Mother");
        wait.until(ExpectedConditions.elementToBeClickable(nomineeRelationOption));
    }
    public void scrollToNomineeEsi() {
((JavascriptExecutor)driver).executeScript("arguments[0].scrollIntoView(true);",esiNomineeName);
	}
    public void fillNomineeEsiDetails() {
scrollToNomineeEsi();
WebElement esiNominee = wait.until(ExpectedConditions.elementToBeClickable(esiNomineeName));
esiNominee.click();
esiNominee.sendKeys(Keys.chord(Keys.CONTROL,"a"),Keys.DELETE,"Rajasekaran");

selectDropdownValue(esiNomineeRelationDropdown, "Father");
wait.until(ExpectedConditions.elementToBeClickable(esiNomineeRelationDropdown));
	}
    public void scrollTOUan() {
    	((JavascriptExecutor)driver).executeScript("arguments[0].scrollIntoView(true);", uanNumberInput);
	}
    public void fillUanNumberDetails() {
    scrollTOUan();
    WebElement uan = wait.until(ExpectedConditions.elementToBeClickable(uanNumberInput));
    uan.click();
    uan.sendKeys(Keys.chord(Keys.CONTROL,"a"),Keys.DELETE,"101646375454");
    wait.until(ExpectedConditions.elementToBeClickable(saveUanDetailsButton)).click();
	}
    public void scrollToCompliance() {
    	((JavascriptExecutor)driver).executeScript("arguments[0].scrollIntoView(true);",ecpApplicableDropdown);
    	((JavascriptExecutor)driver).executeScript("arguments[0].scrollIntoView(true);",esiApplicableDropdown);
    	
	}
    public void fillComplianceDetails() {
    scrollToCompliance();
    WebElement compliancepf = wait.until(ExpectedConditions.elementToBeClickable(compliancePfNumberInput));
    compliancepf.click();
    compliancepf.sendKeys(Keys.chord(Keys.CONTROL,"a"),Keys.DELETE,"PF1234567890");
    
    WebElement complianceVrc = wait.until(ExpectedConditions.elementToBeClickable(complianceVrcNumberInput));
    complianceVrc.click();
    complianceVrc.sendKeys(Keys.chord(Keys.CONTROL,"a"),Keys.DELETE,"VRC1234567890");
    WebElement complianceEsi = wait.until(ExpectedConditions.elementToBeClickable(complianceEsiNumberInput));
    complianceEsi.click();
    complianceEsi.sendKeys(Keys.chord(Keys.CONTROL,"a"),Keys.DELETE,"ESI1234567890");
    selectDropdownValue(ecpApplicableDropdown, "Yes");
    selectDropdownValue(esiApplicableDropdown, "Yes");
	}
    public void scrollToFInalSaveButton() {
        try {
            WebElement finalSaveBtn = new WebDriverWait(driver, Duration.ofSeconds(20))
                .until(ExpectedConditions.elementToBeClickable(
                    By.xpath("//button[contains(text(),'Final Save')]")));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", finalSaveBtn);
            finalSaveBtn.click();
            System.out.println("Clicked Final Save successfully.");
        } catch (Exception e) {
            System.err.println("Could not click Final Save: " + e.getMessage());
        }
    }
}
    