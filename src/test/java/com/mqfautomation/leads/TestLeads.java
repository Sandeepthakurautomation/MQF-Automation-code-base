package com.mqfautomation.leads;

import java.io.FileInputStream;
import java.time.Duration;
import java.util.List;

import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class TestLeads extends BaseClass
{
	@Test(dataProvider = "SearchDataExcel")
	void testLeadCreation(String branch,
            String lastName,
            String firstName,
            String title,
            String gender,
            String mobile,
            String email,
            String idType,
            String idNumber,
            String vehicleCode,
            String newUsed,String policyURL, String status, String financeStatus,String retailPrice, String discount,
         String ethnic, String contactMethod, String salaryDay,
        String basicSalary, String netSalary, String birthCountry, String citizenship,
        String residentStatus, String bondHolder,String employmentType,
        String employerName, String occupation, String occLevel, String industry,
        String maritalStatus, String mobileContract, String bankName, String accountType,
        String accountNumber, String primaryAcc, String address1, String addressDropdown, String Intratetype) throws InterruptedException 
	{
		//--------DMS Login---------------------------
	    driver.get("https://www.seritisolutions.co.za/Demo/web/unauth/logon.aspx");
	    driver.findElement(By.id("txtUserName")).clear();
	    driver.findElement(By.id("txtUserName")).sendKeys("MANAV");
	    driver.findElement(By.id("txtPassword")).clear();
	    driver.findElement(By.id("txtPassword")).sendKeys("Saasworx@11#@##");
	    driver.findElement(By.xpath("//div[@id='pnlSupportedBrowser']/table/tbody")).click();
	    driver.findElement(By.id("btnLogon")).click();
	    driver.findElement(By.xpath("//button[@id='btn-footer-create']/i")).click();
	    driver.manage().window().maximize();
	   //--------Lending App creation page 1-------------------------------
	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	    WebElement branchDropdown = wait.until(ExpectedConditions.elementToBeClickable(By.name("Branch")));
	    new Select(branchDropdown).selectByVisibleText(branch);
	    driver.findElement(By.id("txtClientLastName")).click();
	   driver.findElement(By.id("txtClientLastName")).clear();
	    driver.findElement(By.id("txtClientLastName")).sendKeys(lastName);
	    driver.findElement(By.xpath("//div[@id='modal-body']/div/div/div/div/div/div[7]/div")).click();
	    driver.findElement(By.id("txtClientFirstName")).click();
	   driver.findElement(By.id("txtClientFirstName")).clear();
	    driver.findElement(By.id("txtClientFirstName")).sendKeys(firstName);
	    driver.findElement(By.id("ddlClientTitle")).click();
	    new Select(driver.findElement(By.id("ddlClientTitle"))).selectByVisibleText(title);
	    driver.findElement(By.id("ddlClientGender")).click();
	    new Select(driver.findElement(By.id("ddlClientGender"))).selectByVisibleText(gender);
	    //Thread.sleep(2000);
	    driver.findElement(By.id("txtClientMobileNumber")).click();
	    driver.findElement(By.id("txtClientMobileNumber")).clear();
	    driver.findElement(By.id("txtClientMobileNumber")).sendKeys(mobile);
	    driver.findElement(By.id("txtEmailAddress")).click();
	    driver.findElement(By.id("txtEmailAddress")).clear();
	    driver.findElement(By.id("txtEmailAddress")).sendKeys(email);
	    //Thread.sleep(2000);
	    driver.findElement(By.xpath("//select[contains(@id,'IdType') or contains(@name,'IdType')]")).click();
	    new Select(driver.findElement(By.xpath("//select[contains(@id,'IdType') or contains(@name,'IdType')]"))).selectByVisibleText(idType);
	    driver.findElement(By.id("ddlClientGender")).click();
	    new Select(driver.findElement(By.id("ddlClientGender"))).selectByVisibleText("MALE");
	    driver.findElement(By.xpath("//input[contains(@id,'IdNumber') or contains(@name,'IdNumber')]")).click();
	    driver.findElement(By.xpath("//input[contains(@id,'IdNumber') or contains(@name,'IdNumber')]")).clear();
	    driver.findElement(By.xpath("//input[contains(@id,'IdNumber') or contains(@name,'IdNumber')]")).sendKeys(idNumber);
	    driver.findElement(By.id("aCmBxVehicleCodes_value")).clear();
	    driver.findElement(By.id("aCmBxVehicleCodes_value")).sendKeys(vehicleCode);
	    driver.findElement(By.xpath("//div[@id='aCmBxVehicleCodes_dropdown']/div[3]/div[2]")).click();
	    driver.findElement(By.id("ddlnewUsed")).click();
	    new Select(driver.findElement(By.id("ddlnewUsed"))).selectByVisibleText(newUsed);
	    driver.findElement(By.xpath("//button[@type='submit']")).click();
	   // Thread.sleep(4000);
	    //--------Lending App transaction updation page 2-------------------------------
	    Thread.sleep(4000);
	    driver.get(policyURL);
	    driver.navigate().back();
	    driver.findElement(By.id("ddlPolicyProcessStatus")).click();
	    new Select(driver.findElement(By.id("ddlPolicyProcessStatus"))).selectByVisibleText(status);
	    driver.findElement(By.id("ddlTransactionFinanceStatus")).click();
	    new Select(driver.findElement(By.id("ddlTransactionFinanceStatus"))).selectByVisibleText(financeStatus);
	    driver.findElement(By.id("txtVehicleRetailPrice")).click();
	    driver.findElement(By.id("txtVehicleRetailPrice")).clear();
	    driver.findElement(By.id("txtVehicleRetailPrice")).sendKeys(retailPrice);
	    driver.findElement(By.id("txtVehicleDiscountAmount")).click();
	    driver.findElement(By.id("txtVehicleDiscountAmount")).clear();
	   // driver.findElement(By.id("txtVehicleDiscountAmount")).sendKeys(discount);
	    driver.findElement(By.xpath("//tr[@id='trwCarCashDeposit']/td[2]")).click();
	    driver.findElement(By.id("btnSaveInfo")).click();
	    Thread.sleep(4000);
	//--------Lending App Details updation page 3-------------------------------
	    driver.findElement(By.id("ctl14_1714")).click();
	    driver.findElement(By.xpath("//img[@alt='companylogo']")).click();
	    Thread.sleep(2000);
	   // driver.navigate().refresh();
	    //driver.get(nameLink);
	 //   Thread.sleep(5000);
	//    driver.navigate().refresh();
	   WebElement ng= driver.findElement(By.xpath("//a[@class='ng-binding']"));
	   
	    js.executeScript("arguments[0].click();",ng);
	    

	    
	    driver.findElement(By.name("clientEthnicGroup")).click();
	    new Select(driver.findElement(By.name("clientEthnicGroup"))).selectByVisibleText(ethnic);
	    driver.findElement(By.name("clientContactMethod")).click();
	    new Select(driver.findElement(By.name("clientContactMethod"))).selectByVisibleText(contactMethod);
	    driver.findElement(By.name("clientEmpSalaryDay")).click();
	    new Select(driver.findElement(By.name("clientEmpSalaryDay"))).selectByVisibleText(salaryDay);
	    driver.findElement(By.id("finBasicSalary")).click();
	    //driver.findElement(By.id("finBasicSalary")).clear();
	    driver.findElement(By.id("finBasicSalary")).sendKeys(basicSalary);
	    Thread.sleep(1000);
	    driver.findElement(By.id("finPayslipNettSalary")).click();
	    //driver.findElement(By.id("finPayslipNettSalary")).clear();
	    driver.findElement(By.id("finPayslipNettSalary")).sendKeys(netSalary);
	    Thread.sleep(4000);
	    //--------------------------------
	    
	 // Click on the multiselect dropdown
	    //driver.findElement(By.xpath("//*[@id="clientSourceOfIncomeMultiSelect"]/div/ul/li[1]/a")).click();
	    WebElement incomeBtn = driver.findElement(By.xpath("//*[@id='clientSourceOfIncomeMultiSelect']/div/div/button"));
	    JavascriptExecutor js1 = (JavascriptExecutor) driver;
	    js1.executeScript("arguments[0].click();", incomeBtn);
	    driver.findElement(By.xpath("//*[@id=\"clientSourceOfIncomeMultiSelect\"]/div/ul/li[1]/a")).click();

	    // Wait a bit if options take time to appear
	    Thread.sleep(4000); // or use WebDriverWait for better practice

	    
	    driver.findElement(By.xpath("//form[@id='policyPersonModalVmForm']/div/div/div/div/div[2]/div/div[2]")).click();
	    driver.findElement(By.xpath("//form[@id='policyPersonModalVmForm']/div/div/div/div/div[2]/div/div[2]/div/div/div/div[2]/div[2]/div/button")).click();
	    {
	      Actions builder = new Actions(driver);
	      WebElement from = driver.findElement(By.id("finLoanDeductions"));
	      WebElement to = driver.findElement(By.id("finOtherAllowance"));
	      builder.dragAndDrop(from, to).build().perform();
	    }
	    driver.findElement(By.id("finLoanDeductions")).click();
	    driver.findElement(By.id("finOvertime")).click();
	    driver.findElement(By.id("finOtherIncome")).click();
	    driver.findElement(By.id("finClothingAccounts")).click();
	    Thread.sleep(1000);
	   // driver.findElement(By.id("finClothingAccounts")).clear();
	    driver.findElement(By.id("finClothingAccounts")).sendKeys("1");
	   
	    driver.findElement(By.id("finFurnitureAccounts")).click();
	   // driver.findElement(By.id("finFurnitureAccounts")).clear();
	    //driver.findElement(By.id("finFurnitureAccounts")).sendKeys("500");
	    {
	      Actions builder = new Actions(driver);
	      WebElement from = driver.findElement(By.id("finOtherIncome"));
	    }
	    driver.findElement(By.id("finOtherIncome")).clear();
	    driver.findElement(By.id("finOtherIncome")).sendKeys("");
	    driver.findElement(By.xpath("//div[@id='modal-body']/div/div")).click();
	    driver.findElement(By.xpath("//button[@type='submit']")).click();

	//--------Lending App Bank Details updation page 3-------------------------------
Thread.sleep(3000);
	    driver.findElement(By.id("birthCountryId")).click();
	    new Select(driver.findElement(By.id("birthCountryId"))).selectByVisibleText(birthCountry);
	    driver.findElement(By.id("citizenshipCountryId")).click();
	    new Select(driver.findElement(By.id("citizenshipCountryId"))).selectByVisibleText(citizenship);
	    
	    driver.findElement(By.name("clientResidentialStatus")).click();
	    new Select(driver.findElement(By.name("clientResidentialStatus"))).selectByVisibleText(residentStatus);
	    
	    driver.findElement(By.name("clientFinBondholderBank")).click();
	    new Select(driver.findElement(By.name("clientFinBondholderBank"))).selectByVisibleText(bondHolder);
	    
	    
	    driver.findElement(By.name("clientEmploymentTypeId")).click();
	    new Select(driver.findElement(By.name("clientEmploymentTypeId"))).selectByVisibleText(employmentType);
	    
	    driver.findElement(By.id("empEmployerName")).click();
	    driver.findElement(By.id("empEmployerName")).clear();
	    driver.findElement(By.id("empEmployerName")).sendKeys(employerName);
	    
	    driver.findElement(By.xpath("//form[@id='policyPersonModalVmForm']/div/div/div/div/div[3]/div/div[2]/div/div/div/div[4]/div/label")).click();
	    
	  //  Thread.sleep(2000);
	    
	  //  driver.findElement(By.xpath("//label[@class='required-checkbox' and @for='empProfessionalInd']")).click();
	    
	    driver.findElement(By.name("clientOccupationId")).click();
	    new Select(driver.findElement(By.name("clientOccupationId"))).selectByVisibleText(occupation);
	    
	    driver.findElement(By.name("clientOccupationLevel")).click();
	    new Select(driver.findElement(By.name("clientOccupationLevel"))).selectByVisibleText(occLevel);
	    
	    driver.findElement(By.name("clientIndustry")).click();
	    new Select(driver.findElement(By.name("clientIndustry"))).selectByVisibleText(industry);
	    
	    driver.findElement(By.name("clientMaritalStatus")).click();
	    new Select(driver.findElement(By.name("clientMaritalStatus"))).selectByVisibleText(maritalStatus);
	    
	    driver.findElement(By.id("mobileContractType")).click();
	    new Select(driver.findElement(By.id("mobileContractType"))).selectByVisibleText(mobileContract);
	    
	    driver.findElement(By.xpath("//form[@id='policyPersonModalVmForm']/div/div/div/div/div[2]/div/div[3]/div/div/div/div[2]/button")).click();
	    
	    driver.findElement(By.id("ddlBank")).click();
	    new Select(driver.findElement(By.id("ddlBank"))).selectByVisibleText(bankName);
	    
	    driver.findElement(By.id("clientBankDdlAccountType")).click();
	    new Select(driver.findElement(By.id("clientBankDdlAccountType"))).selectByVisibleText(accountType);
	    driver.findElement(By.id("clientBankTxtAccountNumber")).click();
	    driver.findElement(By.id("clientBankTxtAccountNumber")).clear();
	    
	    driver.findElement(By.id("clientBankTxtAccountNumber")).sendKeys(accountNumber);
	    
	    driver.findElement(By.id("clientBankDdlClientPrimaryAccountInd")).click();
	    new Select(driver.findElement(By.id("clientBankDdlClientPrimaryAccountInd"))).selectByVisibleText(primaryAcc);
	    driver.findElement(By.id("clientBankTxtAccountOpenDate")).click();
	    driver.findElement(By.xpath("(.//*[normalize-space(text()) and normalize-space(.)='Su']" + ")[1]/following::td[3]")).click();
	    driver.findElement(By.id("clientBanklblPayeeEntityNumberIndicator")).click();
	    new Select(driver.findElement(By.id("clientBanklblPayeeEntityNumberIndicator"))).selectByVisibleText("NO");
	    driver.findElement(By.xpath("//button[@type='submit']")).click();
	//--------Lending App Address Details updation page 3----------------------------------------------------------------------
     Thread.sleep(2000);
	    driver.findElement(By.xpath("//*[@id=\"policyPersonModalVmForm\"]/div/div/div/div[2]/div/div/div/div/div/div[1]/div/div/div/div[1]/div/div[2]/div[2]/button[1]")).click();
	    driver.findElement(By.xpath("//div[@class='modal-content']")).click();
	    
	   
	    
	    /*WebDriverWait wait1 = new WebDriverWait(driver, Duration.ofSeconds(10));
	    WebElement okButton = wait1.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[contains(@class,'btn-orange') and normalize-space(text())='Ok']")));
	    JavascriptExecutor js = (JavascriptExecutor) driver;
	    js.executeScript("arguments[0].click();",okButton);*/
	    
	    WebDriverWait wait1 = new WebDriverWait(driver, Duration.ofSeconds(10));
	    WebElement Createbutton = wait1.until(ExpectedConditions.elementToBeClickable(By.xpath("/html/body/div[1]/div/div/div[3]/div/button[1]")));
	    JavascriptExecutor js = (JavascriptExecutor) driver;
	    js.executeScript("arguments[0].click();",Createbutton);

	    //----------------------------------------------------
	    
	    driver.findElement(By.id("addressDetailsTxtClientAddressLine1")).click();
	    driver.findElement(By.id("addressDetailsTxtClientAddressLine1")).clear();
	    driver.findElement(By.id("addressDetailsTxtClientAddressLine1")).sendKeys(address1);
	    
	    driver.findElement(By.id("addressDetails_value")).click();
	    driver.findElement(By.id("addressDetails_value")).clear();
	    driver.findElement(By.id("addressDetails_value")).sendKeys(addressDropdown);
	    driver.findElement(By.xpath("//div[@id='addressDetails_dropdown']/div[3]/div/span")).click();   
	    driver.findElement(By.xpath("//button[@type='submit']")).click();

	 //--------Lending App Address2 Details updation page 3-------------------------------
	    Thread.sleep(2000);
	    driver.findElement(By.xpath("//form[@id='policyPersonModalVmForm']/div/div/div/div[2]/div/div/div/div/div/div[2]/div/div/div/div[2]/div[2]/button")).click();
	    driver.findElement(By.xpath("//div[@id='modal-body']/div/div/div[2]/div/div/div/div/div[2]/div/div[9]")).click();
	    driver.findElement(By.xpath("(.//*[normalize-space(text()) and normalize-space(.)='Create'])[1]/following::button[1]")).click();
	    driver.findElement(By.xpath("//form[@id='policyPersonModalVmForm']/div/div/div/div[2]/div/div/div/div/div/div[3]/div/div/div/div/div/div[2]/div[2]/button")).click();
	    driver.findElement(By.xpath("//div[@id='modal-body']/div/div/div[2]/div/div/div/div/div[2]/div/div[7]")).click();
	    driver.findElement(By.xpath("(.//*[normalize-space(text()) and normalize-space(.)='Create'])[1]/following::button[1]")).click();
	    driver.findElement(By.xpath("//input[contains(@id, 'clientPhysicalAddressDate') and @placeholder='dd mmm yyyy']")).click();
	  
	    driver.findElement(By.xpath("(.//*[normalize-space(text()) and normalize-space(.)='Su'])[1]/following::td[2]")).click();
	    
	    driver.findElement(By.xpath("//input[contains(@id, 'clientEmpCurrentEmploymentStartDate') and @placeholder='dd mmm yyyy']")).click();
	    
	    driver.findElement(By.xpath("(.//*[normalize-space(text()) and normalize-space(.)='Su'])[1]/following::td[2]")).click();
	    driver.findElement(By.xpath("(//input[@type='radio' and @title='Are you a public official in a position of authority?' and contains(@id,'t-radio-')])[2]")).click();
	    driver.findElement(By.xpath("(//input[@type='radio' and @title='Are you related to or associated with a public official in a position of authority?' and contains(@id,'t-radio-')])[2]")).click();
	    driver.findElement(By.xpath("//button[@type='submit']")).click();

	//--------Lending App Details updation page 4-------------------------------

	    //driver.get("https://torquedemo.seritisolutions.co.za/app/transaction/policyapplication?tq=VG9ycXVlU2Vzc2lvbklkPTIxMDM4NXxIYXNXb3JrZmxvd0FjY2Vzcz1GYWxzZXxQYXJlbnRNZW51SWQ9MTcwNXxTdWJNZW51SWQ9MTcxNHxUb3JxdWVQb2xpY3lJZD0xMDIzNzB8VG9ycXVlQ29tcGFueUlkPTE5NjJ8Q29tcGFueVR5cGU9RklOQU5DRXxDbGVhclRxTG9jYWxTdG9yYWdlPTF8");
	   // driver.get(urlLink);
	    Thread.sleep(1000);

	    //-----------------------
	    WebDriverWait wait3 = new WebDriverWait(driver, Duration.ofSeconds(8));
	 // Wait for overlay to go away
	    wait3.until(ExpectedConditions.invisibilityOfElementLocated(By.cssSelector("div.overlay-loader")));
	    Select rateType = new Select(driver.findElement(By.id("finInterestRateType")));
	    rateType.selectByVisibleText(Intratetype);

	    ((JavascriptExecutor) driver).executeScript("window.scrollBy(0,1000)");
	    Thread.sleep(1000);

	    WebElement dateField = driver.findElement(By.xpath("//input[starts-with(@id,'firstRegistrationDate_')]"));
	    ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", dateField);
	    Thread.sleep(500); // small pause to stabilize
	    dateField.click();
	    driver.findElement(By.xpath("//input[starts-with(@id,'firstRegistrationDate_')]")).click();
	    //driver.findElement(By.xpath("//input[starts-with(@id,'firstRegistrationDate_')]")).sendKeys("25 Dec 2024");
	    while(true)
	    {
	    	String expmonthyear="September 2024";
	    	String expday="12";
	    	String actmonthyear=driver.findElement(By.xpath("//div[@class='datepicker-days']/table/thead/tr/th[@class='datepicker-switch']")).getText();
	    	if(expmonthyear.equals(actmonthyear))
	    	{
	    		List<WebElement>l1=driver.findElements(By.xpath("//div[@class='datepicker-days']/table/tbody/tr/td"));
	    		for(WebElement l2:l1)
	    		{
	    			String Actday=l2.getText();
	    			if(expday.equals(Actday))
	    			{
	    				l2.click();
	    				break;
	    			}
	    		}
	    		break;
	    	}
	    	else
	    	{
	    		driver.findElement(By.xpath("//div[@class='datepicker-days']/table/thead/tr/th[@class='prev']")).click();
	    	}
	    }
	  
	    WebElement e = driver.findElement(By.xpath("(//input[@type='radio' and @title='Consent for Credit Provider to share personal information amongst partners' and contains(@id,'t-radio-')])[2]"));
	    js.executeScript("arguments[0].click();",e);
	    WebElement e3= driver.findElement(By.xpath("(//input[@type='radio' and @title='Consent to receive Marketing Information from Credit Provider External Partners' and contains(@id,'t-radio-')])[2]"));
	    js.executeScript("arguments[0].click();",e3);
	    
	    //------------------------------------
	    WebElement radioNo = driver.findElement(By.xpath("(//input[@type='radio' and @title='Consent for Credit Provider to obtain customer bank statements?' and contains(@id,'t-radio-')])[2]"));
	    ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", radioNo);
	    Thread.sleep(500);
	    radioNo.click();
	    
	    //driver.findElement(By.xpath("(//input[@type='radio' and @title='Consent for Credit Provider to obtain customer bank statements?' and contains(@id,'t-radio-')])[2]")).click();
	    driver.findElement(By.xpath("(//input[@type='radio' and @title='The Applicant hereby consents to the Credit Provider requesting income information for verification purposes' and contains(@id,'t-radio-')])[2]")).click();
	    //driver.findElement(By.id("t-radio-1-9751")).click();
	    //driver.findElement(By.id("t-radio-1-9979")).click();
	    //driver.findElement(By.id("t-radio-1-5447")).click();
	    //driver.findElement(By.id("t-radio-1-1399")).click();
	    driver.findElement(By.id("btn-footer-save")).click();
	    Thread.sleep(4000);
	    //driver.findElement(By.xpath("//button[@id='btn-footer-refresh']/i")).click();
	    driver.findElement(By.id("btn-footer-apply")).click();
	    Thread.sleep(3000);
	    driver.findElement(By.xpath("(.//*[normalize-space(text()) and normalize-space(.)='Cancel'])[1]/following::button[1]")).click();
	    Thread.sleep(1000);
	    driver.findElement(By.id("btn-footer-refresh")).click();
	    //---------------------------------------------------

	  }
	  	@DataProvider(name="SearchDataExcel") 
		 public String[][] searchData() throws Exception 
		 {    
			 String[][] sdata=getExcelData(); 
		  return sdata; 
		 } 
		 public String [][] getExcelData() throws  Exception 
		  { 
		   String File_Name="C:\\Users\\Sandeep\\eclipse-workspace\\MQFAUTOMATION\\Excel_file\\LendingApp_TestData.xlsx";    
		   FileInputStream fn=new FileInputStream(File_Name); 
		   XSSFWorkbook WB=new XSSFWorkbook(fn); 
		   XSSFSheet WS=WB.getSheetAt(0); 
		   int Row=WS.getLastRowNum()+1; 
		   int Col=WS.getRow(0).getLastCellNum(); 
		   String data[][]=new String[Row-1][Col]; 
		   for(int i=1;i<Row;i++) 
		   { 
		    for(int j=0;j<Col;j++) 
		    { 
		     data[i-1][j]=WS.getRow(i).getCell(j).toString(); 
		      
		    } 
		   } 
		   WB.close(); 
		   return data; 
		  }

	  
		
	}


