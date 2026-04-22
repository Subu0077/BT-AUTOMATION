package ExternalWorkForce.BeeForceProducts.Onboarding;

import java.io.File;
import java.time.Duration;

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

public class selfOnboardingDataEntry {
	WebDriver driver;
	WebDriverWait wait;
	Actions actions;
	JavascriptExecutor js;

	public selfOnboardingDataEntry(WebDriver driver) {
		super();
		this.driver = driver;
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(120));
        this.actions = new Actions(driver);
        this.js=(JavascriptExecutor)driver;
		PageFactory.initElements(driver, this);
	}
    @FindBy(xpath = "//div[text()='Bad credentials']")
    private WebElement errormessage;
    
	@FindBy(id="username")
	private WebElement username;
	
	@FindBy(name="password")
	private WebElement password;
	@FindBy(xpath ="//button[text()='Login']")
	private WebElement Login;
	
	@FindBy(xpath="(//div[@role='button'])[2]")
    private WebElement onboarding;
	
	@FindBy(xpath = "//input[@role='combobox' and @placeholder='Select Function']")
	private WebElement functionInput;
	
	@FindBy(xpath="//input[@role='combobox' and @placeholder='Select Sub Function']")
	private WebElement subfuctionInput;
	
	@FindBy(xpath="//input[@role='combobox' and @placeholder='Select Category/Designation']")
	private WebElement designationInput;
	
	@FindBy(xpath="//input[@role='combobox' and @placeholder='Select Location/Town']")
	private WebElement loctaionInput;
	
	@FindBy(xpath = "//button[text()='Proceed']")
	private WebElement proceed;
	
	@FindBy(xpath="//p[contains(text(),'Employee Upload')]")
	private WebElement employeeupload;
	
	@FindBy(xpath="(//button[contains(text(),'Download Template')])")
	private WebElement downloadTemplate;
	
	@FindBy(xpath="//button[contains(text(),'Upload')]")
	private WebElement uploadtemplate;
	
	@FindBy(xpath="(//p[text()='Mobile Pending'])[1]")
    private WebElement pendingWithMobile;
	
	@FindBy(xpath = "//button[@type='submit' and text()='Submit']")
	private WebElement selfSubmit;
	
	@FindBy(xpath = "(//input[@inputmode='numeric'])[1]")
	private WebElement aadharField;
	
	@FindBy(xpath ="(//input[@inputmode='numeric'])[2]")
	private WebElement phnoField;
	
	@FindBy(xpath="(//button[@type='button'])[30]")
	private WebElement save;
	
	@FindBy(xpath = "//input[@inputmode='numeric']")
	private WebElement otpField;
	
	@FindBy(xpath ="//button[text()='Submit']")
	private WebElement websubmit;
	
	@FindBy(xpath = "(//div[@role='combobox'])[1]")
    private WebElement bloodGroupDropdown;

    @FindBy(xpath = "(//div[@role='combobox'])[2]")
    private WebElement maritalStatusDropdown;
    
    @FindBy(xpath="//p[text()='Father Name']/following::input[@placeholder='Enter Father Name']")
    private WebElement fatherNameInput;
  
    @FindBy(xpath = "//button[text()='Next']")
    private WebElement nextbutton;
    
    @FindBy(xpath = "//video")
    private WebElement cameraPreview;

    @FindBy(xpath = "//button[@type='button' and normalize-space()='Capture']")
    private WebElement captureBtn;
    
    @FindBy(xpath="//button[@type='button' and text()='Re-Initiate Service']")
    private WebElement reInitiateBtn;
    
    @FindBy(xpath = "//button[text()='Submit']")
    private WebElement submitBtn;
	
    @FindBy(xpath ="//p[text()='Bank Details']/following::p[text()='Bank Name']/following::input[@placeholder='Enter Bank Name']")
    private WebElement bankNameInput;
    
    @FindBy(xpath="//p[text()='Bank Details']/following::p[text()='Bank Account Number']/following::input[@placeholder='Enter Bank Account Number']")
	private WebElement bankAccountInput;
    
    @FindBy(xpath="//p[text()='Bank Details']/following::p[text()='IFSC Code']/following::input[@placeholder='Enter IFSC Code']")
    private WebElement ifscInput;
    
    @FindBy(xpath="//p[text()='Bank Details']/following::button[text()='Next']")
    private WebElement bankNextButton;
    
    @FindBy(xpath = "//h6[text()='Bank Account Verification']/ancestor::div[contains(@class,'MuiBox-root')]//p[text()='Bank Account Verification Success']")
    private WebElement bankVerificationSuccessMessage;
    
    @FindBy(xpath = "//button[@type='button' and text()='Continue']")
    private WebElement continueBtn;
    
    @FindBy(xpath = "//p[text()='Additional Documents']/following::button[@type='button' and text()='Next']")
    private WebElement additionalDocsNextButton;
    
    @FindBy(xpath = "//canvas[@height='200']")
    private WebElement signaturePad;
    
    @FindBy(xpath="//button[@type='button' and text()='Clear']")
    private WebElement clearSignatureBtn;
    
    @FindBy(xpath="//input[@type='file']")
    private WebElement signatureFileUpload;
    
    @FindBy(xpath="//span[text()='Accept Terms And Conditions']/preceding::input[@type='checkbox'][1]")
    private WebElement declarationCheckbox;
    
    @FindBy(xpath = "//button[@type='button' and text()='Submit']")
    private WebElement finalSubmitBtn;
	
	
private By upload;
	
	public void login(String user, String pass) {
	    wait.until(ExpectedConditions.visibilityOf(username)).clear();
	    username.sendKeys(user);
	    password.clear();
	    password.sendKeys(pass);
	    Login.click();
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
	public void SelfOnboarding() {

	 
	    WebElement onboardingMenu = wait.until(ExpectedConditions.elementToBeClickable(
	            By.xpath("(//div[@role='button'])[2]")
	    ));
	    onboardingMenu.click();

	    WebElement employeeUploadMenu = wait.until(ExpectedConditions.elementToBeClickable(
	            By.xpath("//p[contains(text(),'Employee Upload')]")
	    ));
	    employeeUploadMenu.click();
	}
	public void selfDashboard(String mobileNumber) {

	    WebElement dashboard = wait.until(ExpectedConditions.elementToBeClickable(
	            By.xpath("//p[contains(text(),'Dashboard')]")
	    ));
	    dashboard.click();

	    WebElement searchBox = wait.until(ExpectedConditions.visibilityOfElementLocated(
	            By.id("filterSearch")
	    ));
	    searchBox.clear();
	    searchBox.sendKeys(mobileNumber);

	    WebElement filterBtn = wait.until(ExpectedConditions.elementToBeClickable(
	            By.xpath("//button[contains(text(),'Filter') and @type='button']")
	    ));

	    ((JavascriptExecutor) driver).executeScript("arguments[0].click();", filterBtn);

	    // Wait for table load
	    wait.until(ExpectedConditions.visibilityOfElementLocated(
	            By.xpath("//table//tbody//tr")
	    ));

	    // Click Mobile Pending
	    WebElement mobilePending = wait.until(ExpectedConditions.elementToBeClickable(
	            By.xpath("(//p[text()='Mobile Pending'])[1]")
	    ));

	    ((JavascriptExecutor) driver).executeScript("arguments[0].click();", mobilePending);
	}
	public void clickEmpID() {

	       WebElement emp = wait.until(ExpectedConditions.elementToBeClickable(
	               By.xpath("//table//tr//td[p[text()='O-31192375']]")));

	       actions.moveToElement(emp).click().perform();
	   }
	   
	   public void clickDownloadTemplate() {
			wait.until(ExpectedConditions.elementToBeClickable(downloadTemplate)).click();
		}
		public void selectDropdown(WebElement dropdownField, String value) {

		    wait.until(ExpectedConditions.elementToBeClickable(dropdownField)).click();

		    dropdownField.click();;
		    dropdownField.sendKeys(value);

		    By option = By.xpath("//ul[@role='listbox']//li[normalize-space()='" + value + "']");

		    WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(option));

		    element.click();
		}
		public void selectFunction(String functionName) {
		selectDropdown(functionInput, functionName);
		}
		public void selectSubfunction(String subfunctionName) {
		selectDropdown(subfuctionInput, subfunctionName);
		}
		public void selectdesignation(String designationName) {
		selectDropdown(designationInput, designationName);
		}
		public void selectlocation(String locationName) {
		selectDropdown(loctaionInput, locationName);
		}
		public void clickProceed() {
		wait.until(ExpectedConditions.elementToBeClickable(proceed)).click();
		}
		public void uploadExcel(String filePath) {
	        WebElement uploadInput = wait.until(ExpectedConditions.presenceOfElementLocated(
	                By.xpath("//input[@type='file']")
	        ));
	        ((JavascriptExecutor) driver).executeScript(
	                "arguments[0].style.display='block'; arguments[0].style.visibility='visible';", uploadInput
	        );
	        uploadInput.sendKeys(filePath);
	        System.out.println("Uploaded File: " + filePath);
	    }
	  public void uploadTheTemplate() {
	wait.until(ExpectedConditions.elementToBeClickable(uploadtemplate)).click();
	  }
	    public String getUploadStatus() {

	        WebElement status = wait.until(
	            ExpectedConditions.visibilityOfElementLocated(
	                By.xpath("(//table//tbody//tr[1]//td[4])")
	            )
	        );

	        return status.getText();
	    }
	    public String getDownloadedExcelPath(String downloadPath, String fileName) {

		    File dir = new File(downloadPath);

		    File latestFile = null;

		    for (int i = 0; i < 20; i++) {

		        File[] files = dir.listFiles();

		        if (files != null) {
		            for (File file : files) {

		                if (file.getName().contains(fileName)&& file.length() > 0) {

		                    latestFile = file;
		                    break;
		                }
		            }
		        }

		        if (latestFile != null) {

		            System.out.println("Downloaded File Found : " + latestFile.getName());

		            return latestFile.getAbsolutePath();
		        }

		        try {
		            Thread.sleep(2000);
		        } catch (InterruptedException e) {}
		    }

		    throw new RuntimeException("Template not downloaded: " + fileName);
		}
		public void softDeleteEmployee(String mobileNumber, String empTempId) throws InterruptedException {

		    JavascriptExecutor js = (JavascriptExecutor) driver;

		    wait.until(ExpectedConditions.elementToBeClickable(
		            By.xpath("//p[contains(text(),'Dashboard')]"))).click();

		    WebElement searchBox = wait.until(ExpectedConditions.visibilityOfElementLocated(
		            By.id("filterSearch")));

		    searchBox.clear();
		    searchBox.sendKeys(mobileNumber);

		    wait.until(ExpectedConditions.elementToBeClickable(
		            By.xpath("//button[text()='Filter']"))).click();

		    // Click Soft Delete
		    WebElement softDeleteBtn = wait.until(ExpectedConditions.elementToBeClickable(
		            By.xpath("//p[contains(text(),'Soft Delete')]")));
		    softDeleteBtn.click();

		    // Enter Employee Temp ID
		    WebElement empIdBox = wait.until(ExpectedConditions.visibilityOfElementLocated(
		            By.xpath("//textarea[@placeholder='Enter valid employee numbers (one per line or comma separated)']")));

		    empIdBox.clear();
		    empIdBox.sendKeys(empTempId);

		    wait.until(ExpectedConditions.elementToBeClickable(
		            By.xpath("//button[contains(text(),'Search')]"))).click();

		    // Wait for table row
		    wait.until(ExpectedConditions.visibilityOfElementLocated(
		            By.xpath("//table//tbody//tr")));

		    // Locate checkbox
		    By checkboxLocator = By.xpath("//table//tbody//tr[1]//input[@type='checkbox']");

		    WebElement checkbox = wait.until(ExpectedConditions.presenceOfElementLocated(checkboxLocator));

		    js.executeScript("arguments[0].scrollIntoView({block:'center'});", checkbox);

		    js.executeScript("arguments[0].click();", checkbox);

		    System.out.println("Checkbox selected");

		    By deleteBtnLocator = By.xpath("//button[contains(text(),'Delete Selected')]");

		    WebElement deleteBtn = wait.until(driver -> {
		        WebElement btn = driver.findElement(deleteBtnLocator);
		        return btn.isEnabled() ? btn : null;
		    });

		    js.executeScript("arguments[0].scrollIntoView({block:'center'});", deleteBtn);
		    deleteBtn.click();

		    System.out.println("Delete button clicked");
		}

	    public void closeSuccessPopup() {
		    try {
		        WebDriverWait shortWait = new WebDriverWait(driver, Duration.ofSeconds(10));

		        WebElement okBtn = shortWait.until(ExpectedConditions.elementToBeClickable(
		                By.xpath("//button[@type='button' and text()='OK']")
		        ));

		        okBtn.click();

		        shortWait.until(ExpectedConditions.invisibilityOfElementLocated(
		                By.xpath("//div[contains(@class,'MuiDialog-container')]")
		        ));

		        System.out.println("Success popup closed");

		    } catch (Exception e) {
		        System.out.println("Popup not present, continuing...");
		    }
		}
	    public void loginWithManualPassword(String mobileNumber) {

	        wait.until(ExpectedConditions.visibilityOf(username)).clear();
	        username.sendKeys(mobileNumber);

	        wait.until(ExpectedConditions.visibilityOf(password)).click();
	        System.out.println("👉 Enter password manually...");

	        wait.until(driver -> password.getAttribute("value").length() >= 6);

	        System.out.println("✅ Password entered, clicking login...");

	        wait.until(ExpectedConditions.elementToBeClickable(Login)).click();

	        WebElement submitBtn = wait.until(ExpectedConditions.elementToBeClickable(
	                By.xpath("//button[@type='submit' and text()='Submit']")
	        ));

	        submitBtn.click();
	        System.out.println("✅ Submit clicked");


	        wait.until(ExpectedConditions.visibilityOfElementLocated(
	                By.xpath("//button[contains(text(),'Aadhaar OTP')]")
	        ));

	        System.out.println("✅ Aadhaar page loaded");
	    }
	    
	    public void aadharVerification(String aadharNumber) {
	        wait.until(ExpectedConditions.elementToBeClickable(aadharField));
	        aadharField.sendKeys(aadharNumber);
	    	}
	    	public void phnoVerification(String phno) {
	        wait.until(ExpectedConditions.elementToBeClickable(phnoField));
	        phnoField.sendKeys(phno);
	    	}
	    	
	    	public void saveandcontinue() {

	    	    wait.until(ExpectedConditions.elementToBeClickable(save)).click();

	    	

	    	        WebDriverWait shortWait = new WebDriverWait(driver, Duration.ofSeconds(20));

	    	        shortWait.until(ExpectedConditions.visibilityOfElementLocated(
	    	                By.xpath("//button[contains(text(),'Aadhaar OTP')]")
	    	        ));

	    	        System.out.println("OTP button appeared");

	    	}
	    	private By webOtp = By.xpath("//button[contains(text(),'Aadhaar OTP')]");
	    	
	    	public void webotp() {
	    		WebDriverWait fastWait = new WebDriverWait(driver, Duration.ofSeconds(25));
	    		fastWait.pollingEvery(Duration.ofMillis(200));
	    		    WebElement otpButton = fastWait.until(
	    		            ExpectedConditions.visibilityOfElementLocated(webOtp)
	    		    );

	    		    otpButton.click();
	    		    wait.until(ExpectedConditions.elementToBeClickable(otpField));
	    		    js.executeScript("arguments[0].scrollIntoView({block:'center'});", otpField);
	    		    otpField.click();
	    	}
	    	public void waitForManualOtpEntry() {

	    		wait.until(ExpectedConditions.visibilityOf(otpField));

	    	    System.out.println("Please enter OTP manually in UI...");

	    	    wait.until(driver -> otpField.getAttribute("value").length() == 6);

	    	}
	    	public void submitweb() {
	        wait.until(ExpectedConditions.elementToBeClickable(websubmit)).click();
	    	}
	    	public void selectDropdownOption(WebElement dropdown, String optionText) {
	            wait.until(ExpectedConditions.elementToBeClickable(dropdown)).click();

	            By optionLocator = By.xpath("//ul[@role='listbox']//li[normalize-space()='" + optionText + "']");
	            WebElement option = wait.until(ExpectedConditions.elementToBeClickable(optionLocator));

	            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", option);

	            option.click();
	        }
	    	public void selectBloodGroup(String bloodGroup) {
	            selectDropdownOption(bloodGroupDropdown, bloodGroup);
	        }

	        public void selectMaritalStatus(String status) {
	            selectDropdownOption(maritalStatusDropdown, status);
	        }
	        public void enterFatherName() {
	    WebElement fatherName = wait.until(ExpectedConditions.elementToBeClickable(fatherNameInput));
	    fatherName.click();
	    fatherName.sendKeys(Keys.chord(Keys.CONTROL,"a"),Keys.DELETE,"Rajasekaran");
	    	}
	        public void capturePhotoWithManualAdjustment() {

	            wait.until(ExpectedConditions.visibilityOf(cameraPreview));

	            try { Thread.sleep(20000); } catch (Exception e) {}

	            wait.until(ExpectedConditions.elementToBeClickable(captureBtn)).click();
	            System.out.println("Photo captured");

	            wait.until(ExpectedConditions.elementToBeClickable(
	                    By.xpath("//button[text()='Submit']"))).click();

	            System.out.println("Submit clicked");

	            WebDriverWait shortWait = new WebDriverWait(driver, Duration.ofSeconds(10));

	            try {
	                shortWait.until(ExpectedConditions.visibilityOfElementLocated(
	                        By.xpath("//p[text()='Bank Details']")
	                ));

	                System.out.println("✅ Valid face → Navigated to Bank Details");
	                return;

	            } catch (Exception e1) {

	                try {
	                    WebElement reinitiateBtn = shortWait.until(
	                            ExpectedConditions.visibilityOfElementLocated(
	                                    By.xpath("//button[@type='button' and text()='Re-Initiate Service']")
	                            )
	                    );

	                    System.out.println("❌ Invalid face → Reinitiate");

	                    ((JavascriptExecutor) driver).executeScript(
	                            "arguments[0].click();", reinitiateBtn
	                    );

	                    wait.until(ExpectedConditions.visibilityOf(cameraPreview));

	                    try { Thread.sleep(20000); } catch (Exception e) {}

	                    wait.until(ExpectedConditions.elementToBeClickable(captureBtn)).click();
	                    System.out.println("Second capture done");

	                    wait.until(ExpectedConditions.elementToBeClickable(
	                            By.xpath("//button[text()='Submit']"))).click();

	                    wait.until(ExpectedConditions.visibilityOfElementLocated(
	                            By.xpath("//p[text()='Bank Details']")
	                    ));

	                    System.out.println("After retry → Bank page reached");

	                } catch (Exception e2) {
	                    throw new RuntimeException(" X Neither Bank page nor Reinitiate appeared!");
	                }
	            }
	        }
	        public void bankDetails() {
	        	wait.until(ExpectedConditions.visibilityOfElementLocated(
	                    By.xpath("//p[text()='Bank Details']")
	            ));
	        	WebElement bankName = wait.until(ExpectedConditions.elementToBeClickable(bankNameInput));
	    		bankName.click();
	    		bankName.sendKeys(Keys.chord(Keys.CONTROL,"a"),Keys.DELETE,"HDFC Bank");

	    		WebElement accountNumber = wait.until(ExpectedConditions.elementToBeClickable(bankAccountInput));
	    		accountNumber.click();
	    		accountNumber.sendKeys(Keys.chord(Keys.CONTROL,"a"),Keys.DELETE,"50100774951355");

	    		WebElement ifscCode = wait.until(ExpectedConditions.elementToBeClickable(ifscInput));
	    		ifscCode.click();
	    		ifscCode.sendKeys(Keys.chord(Keys.CONTROL,"a"),Keys.DELETE,"HDFC0004264");
	    		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", bankNextButton);
	            
	    		scrollToElement(bankNextButton);
	    		wait.until(ExpectedConditions.elementToBeClickable(bankNextButton)).click();
	    		wait.until(ExpectedConditions.visibilityOf(bankVerificationSuccessMessage));
	    		 ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", continueBtn);
	    		wait.until(ExpectedConditions.elementToBeClickable(continueBtn)).click();
	    		wait.until(ExpectedConditions.elementToBeClickable(additionalDocsNextButton)).click();
	    		
	    	}
	        public void TermsAndConditions(String filePath) {

	            try {
	                wait.until(ExpectedConditions.visibilityOf(signaturePad));
	                scrollToElement(signaturePad);

	                drawSignature();
	                Thread.sleep(1000);

	                scrollToElement(clearSignatureBtn);
	                wait.until(ExpectedConditions.elementToBeClickable(clearSignatureBtn));
	                jsClick(clearSignatureBtn);
	                Thread.sleep(800);

	                scrollToElement(signatureFileUpload);
	                makeElementVisible(signatureFileUpload);
	                signatureFileUpload.sendKeys(filePath);

	                System.out.println("✅ Signature uploaded");

	                //STEP 4: FIXED CHECKBOX CLICK

	                By checkboxLocator = By.xpath(
	                    "//span[text()='Accept Terms And Conditions']/ancestor::label//input[@type='checkbox']"
	                );

	                WebElement checkbox = wait.until(ExpectedConditions.presenceOfElementLocated(checkboxLocator));

	                scrollToElement(checkbox);

	                ((JavascriptExecutor) driver).executeScript("arguments[0].click();", checkbox);

	                Thread.sleep(500);
	                boolean isChecked = (Boolean) ((JavascriptExecutor) driver)
	                        .executeScript("return arguments[0].checked;", checkbox);

	                if (!isChecked) {
	                    throw new RuntimeException("❌ Checkbox NOT selected!");
	                }

	                System.out.println("✅ Checkbox selected");

	                // STEP 5: Submit

	                scrollToElement(finalSubmitBtn);

	                wait.until(driver -> finalSubmitBtn.isEnabled());

	                jsClick(finalSubmitBtn);

	                System.out.println("✅ Form submitted successfully");

	            } catch (Exception e) {
	                throw new RuntimeException("❌ Error in TermsAndConditions: " + e.getMessage(), e);
	            }
	        }

	        public void drawSignature() {

	            actions.moveToElement(signaturePad, 30, 30)
	            .clickAndHold()
	            .pause(Duration.ofMillis(300))
	            .moveByOffset(60, 20)
	            .pause(Duration.ofMillis(200))
	            .moveByOffset(50, -15)
	            .pause(Duration.ofMillis(200))
	            .moveByOffset(40, 25)
	            .release()
	            .perform();
	    }
	        public void jsClick(WebElement element) {
	            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);
	        }
	        public void makeElementVisible(WebElement element) {
	            ((JavascriptExecutor) driver)
	                .executeScript("arguments[0].style.display='block';", element);
	        }

	        public void scrollToElement(WebElement element) {
	            ((JavascriptExecutor) driver)
	                    .executeScript("arguments[0].scrollIntoView({block:'center'});", element);
	        }
	        public void button() throws InterruptedException {
	       	 try {
	       	        WebElement nextBtn = wait.until(ExpectedConditions.elementToBeClickable(nextbutton));
	       	        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", nextBtn);
	       	        nextBtn.click();
	       	        System.out.println("Next button clicked successfully");
	       	    } catch (Exception e) {
	       	        throw new RuntimeException("Next button not found or clickable", e);
	       	    }
	   	}	
}
