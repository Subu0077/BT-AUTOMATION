package ExternalWorkForce.BeeForceProducts.CHRMS;

import java.time.Duration;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class CHRMSHome {

    WebDriver driver;
    WebDriverWait wait;
    Actions actions;
    JavascriptExecutor js;

    public CHRMSHome(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        this.actions = new Actions(driver);
        this.js = (JavascriptExecutor) driver;
        PageFactory.initElements(driver, this);
    }
    @FindBy(xpath="(//div[@role='button'])[1]")
    private WebElement core;

    @FindBy(xpath ="(//div[@role='button'])[2]")
    private WebElement organizationmaster;

    @FindBy(xpath = "(//div[@role='button'])[3]")
    private WebElement datamanagement;

    @FindBy(xpath="(//div[@role='button'])[4]")
    private WebElement employeemanagement;

    @FindBy(xpath="(//p[text()='Employee Number']/following::input[@type='text'])[1]")
    private WebElement employeenumber;

    @FindBy(xpath = "//p[text()='Employee Name']/following::input[@type='text']")
    private WebElement employeename;

    @FindBy(xpath="(//p[text()='Status']/following::div[@role='combobox'])[1]")
    private WebElement status;

    @FindBy(xpath = "//table//thead//tr//th//div[text()='Employee ID']/following::td[text()='MGR1004621']")
    private WebElement employeetable;

    @FindBy(xpath="//button[@type='button' and text()='SUBMIT']")
    private WebElement coreSubmit;

    @FindBy(xpath ="//p[text()='FIXED_CTC']/following::input[@type='text']")
    private WebElement fixedctc;

    @FindBy(xpath="//p[text()='COST TO COMPANY']/following::input[@type='text']")
    private WebElement costtocompany;
    
    @FindBy(xpath="(//button[@type='button'])[1]")
    private WebElement extend;

    @FindBy(xpath = "(//p[contains(text(),'Employee Search')])")
    private WebElement employee;

    @FindBy(xpath="(//li[@role='menuitem'])[4]")
    private WebElement reports;

    @FindBy(xpath = "(//a[@role='menuitem'])[2]")
    private WebElement employeeFullList;
    
    @FindBy(xpath="(//p[text()='Status']/following::div[@role='combobox'])[1]")
    private WebElement employeeFullListStatus;
    
    @FindBy(xpath="(//p[text()='Criteria']/following::div[@role='combobox'])[1]")
    private WebElement criteria;
    
    @FindBy(xpath="(//p[text()='From Date ']/following::input[@placeholder='DD-MM-YYYY'])[1]")
    private WebElement coreFromDate;
    
    @FindBy(xpath = "(//p[text()='From Date ']/following::input[@placeholder='DD-MM-YYYY'])[2]")
    private WebElement coreToDate;
    
    @FindBy(xpath="//button[@type='button' and text()='Generate Report']")
    private WebElement generateReport;
    
    @FindBy(xpath="//p[text()='Report request submitted successfully']/following::button[text()='OK']")
    private WebElement popup;
    
    @FindBy(xpath="//button[@aria-label='Refresh Data']")
    private WebElement refresh;
    
    @FindBy(xpath="(//tbody//tr//td[4]//button)[1]")
    private WebElement completedStatus;


    public void waitForUIToBeStable() {

        if (!driver.findElements(By.xpath("//div[contains(@class,'MuiBackdrop-root')]")).isEmpty()) {
            wait.until(ExpectedConditions.invisibilityOfElementLocated(
                By.xpath("//div[contains(@class,'MuiBackdrop-root')]")));
        }

        if (!driver.findElements(By.xpath("//div[contains(@class,'MuiDialog-container')]")).isEmpty()) {
            wait.until(ExpectedConditions.invisibilityOfElementLocated(
                By.xpath("//div[contains(@class,'MuiDialog-container')]")));
        }
    }

    public void fastClick(WebElement element) {
        try {
            wait.until(ExpectedConditions.elementToBeClickable(element)).click();
        } catch (Exception e) {
            js.executeScript("arguments[0].click();", element);
        }
    }

    public void coresearch() {
        fastClick(core);
    }

    public void organizationmastersearch() {
    	fastClick(organizationmaster);
    }

    public void datamanagementsearch() {
    	fastClick(datamanagement);
    }

    public void employeemanagementsearch() {
    	fastClick(employeemanagement);
    }

    public void reportssearch() {
    	fastClick(reports);
    }

    public void employeefulllistsearch() {
    	fastClick(employeeFullList);
    }
    public void employeeFullListStatusSearch(String value,String criteriaValue,String from,String To) {
    fastClick(employeeFullListStatus);
    By option = By.xpath("//ul[@role='listbox']//li[normalize-space()='" + value + "']");
    WebElement opt = wait.until(ExpectedConditions.visibilityOfElementLocated(option));
    js.executeScript("arguments[0].click();", opt);

    actions.sendKeys(Keys.ESCAPE).perform();
    
    fastClick(criteria);
    By drop = By.xpath("//ul[@role='listbox']//li[normalize-space()='" + criteriaValue + "']");
    WebElement dd = wait.until(ExpectedConditions.visibilityOfElementLocated(drop));
    js.executeScript("arguments[0].click();", dd);
    js.executeScript("arguments[0].click();",dd);
    actions.sendKeys(Keys.ESCAPE).perform();
    
   WebElement fromDate = wait.until(ExpectedConditions.elementToBeClickable(coreFromDate));
   fromDate.clear();
   fromDate.sendKeys(from);
   
   WebElement toDate = wait.until(ExpectedConditions.elementToBeClickable(coreToDate));
   toDate.clear();
   toDate.sendKeys(To);
   
   wait.until(ExpectedConditions.elementToBeClickable(generateReport)).click();
   try {
		wait.until(ExpectedConditions.elementToBeClickable(popup)).click();
		System.out.println("popup handled");
	} catch (Exception e) {
System.out.println("popup not handled");	}
	}
    public void employeeSearch(String value) throws InterruptedException {

        // Open Employee Search
    	fastClick(employee);

        // Employee Number
        WebElement empno = wait.until(ExpectedConditions.elementToBeClickable(employeenumber));
        empno.sendKeys(Keys.chord(Keys.CONTROL,"a"), Keys.DELETE, "MGR1004621");

        // Employee Name
        WebElement empname = wait.until(ExpectedConditions.elementToBeClickable(employeename));
        empname.sendKeys(Keys.chord(Keys.CONTROL,"a"), Keys.DELETE, "Sana Harshitha");

        // Status Dropdown
        fastClick(status);

        By option = By.xpath("//ul[@role='listbox']//li[normalize-space()='" + value + "']");
        WebElement opt = wait.until(ExpectedConditions.visibilityOfElementLocated(option));
        js.executeScript("arguments[0].click();", opt);

        actions.sendKeys(Keys.ESCAPE).perform();

        // Select Employee
        fastClick(employeetable);

        // Scroll Tabs
        WebElement tabContainer = wait.until(ExpectedConditions.presenceOfElementLocated(
                By.xpath("//div[@role='tablist']")));

        By vendorTabBy = By.xpath("//span[normalize-space()='Vendor resource Fixed CTC Components']");

        for (int i = 0; i < 10; i++) {
            try {
                WebElement vendorTab = driver.findElement(vendorTabBy);
                if (vendorTab.isDisplayed()) {
                    js.executeScript("arguments[0].click();", vendorTab);
                    break;
                }
            } catch (Exception e) {}

            js.executeScript("arguments[0].scrollLeft += 200;", tabContainer);
            Thread.sleep(300);
        }

        // Fixed CTC
        WebElement fixed = wait.until(ExpectedConditions.elementToBeClickable(fixedctc));
        fixed.sendKeys(Keys.chord(Keys.CONTROL,"a"), Keys.DELETE, "10000");

        // CTC
        WebElement ctc = wait.until(ExpectedConditions.elementToBeClickable(costtocompany));
        ctc.sendKeys(Keys.chord(Keys.CONTROL,"a"), Keys.DELETE, "12000");

        // Submit
        fastClick(coreSubmit);

        //Force UI refresh (fix freeze)
        js.executeScript("document.body.style.zoom='100%'");

        // Wait UI stable
        waitForUIToBeStable();

        // Click Core again
        WebElement coreBtn = driver.findElement(By.xpath("(//div[@role='button'])[1]"));
        fastClick(coreBtn);
    }
   
    public void refreshUntilCompletedAndDownloadFirstRow() {

        int maxRetry = 20;

        for (int i = 0; i < maxRetry; i++) {

            try {
                Thread.sleep(5000);

                //Refresh button click
                wait.until(ExpectedConditions.elementToBeClickable(refresh)).click();

                //Get FIRST ROW (latest report)
                WebElement firstRow = wait.until(
                        ExpectedConditions.visibilityOfElementLocated(By.xpath("//tbody//tr[1]"))
                );

                //Get status from FIRST ROW
                WebElement statusElement = firstRow.findElement(By.xpath("./td[3]"));
                String status = statusElement.getText().trim();

                System.out.println("Row 1 Status: " + status);

                //If completed → click download in SAME ROW
                if (status.equalsIgnoreCase("Completed")) {

                    WebElement downloadBtn = firstRow.findElement(By.xpath("./td[4]//button"));

                    wait.until(ExpectedConditions.elementToBeClickable(downloadBtn)).click();

                    System.out.println("✅ Download clicked for FIRST ROW");
                    return;
                }

                System.out.println("⏳ Still InQueue... retrying");

            } catch (Exception e) {
                System.out.println("Retry error: " + e.getMessage());
            }
        }

        throw new RuntimeException("❌ Report not completed in time");
    }
}