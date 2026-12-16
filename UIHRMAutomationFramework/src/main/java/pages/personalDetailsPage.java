package pages;



import java.util.List;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;


import base.BasePage;
 
public class personalDetailsPage extends BasePage
{

	
	private static final Logger logger =
	        LogManager.getLogger(personalDetailsPage.class);
	
	
	@FindBy(xpath="//input[@name='firstName']")
	WebElement empFirstName;
	@FindBy(xpath="//button[@type=\"submit\" and text()=\" Save \"]")
	WebElement saveButton;
	@FindBy(xpath="//input[@name='lastName']")
	WebElement empLastName;
	@FindBy(xpath="//label[text()='Employee Id']/ancestor::div[contains(@class,'oxd-input-group')]//input")
	WebElement empId;
	@FindBy(xpath="//input[@name=\"firstName\"]/ancestor::div[contains(@class,'oxd-input-group oxd-input-field-bottom-space')]//span[text()=\"Required\"]")
	WebElement firstNameMandatoryText;
	//@FindBy(xpath="//*[contains(@class,'oxd-text oxd-text--p oxd-text--toast-message oxd-toast-content-text')]")
	//WebElement successfullyUpdatedText;
		
	
	public personalDetailsPage(WebDriver driver) {
		super(driver);
		 initializeElements();
	}
	
	public void updateFirstName(String firstname)
	{
		wait.until(ExpectedConditions.invisibilityOfElementLocated(By.cssSelector(".oxd-loading-spinner")));
		waitForFormLoader();
		By firstNameLocator = By.xpath("//input[@name='firstName']");
		WebElement empFirstName=wait.until(ExpectedConditions.visibilityOfElementLocated(firstNameLocator));
		empFirstName.click();
		empFirstName.sendKeys(Keys.CONTROL, "a");
		empFirstName.sendKeys(Keys.BACK_SPACE);
		empFirstName.sendKeys(firstname);
		logger.info("firstname field updated as ", firstname);
	}
	
	public void clickSave()
	{
		waitForFormLoader();
		wait.until(ExpectedConditions.invisibilityOfElementLocated(By.cssSelector(".oxd-loading-spinner")));
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript(
		        "arguments[0].scrollIntoView({block:'center', inline:'nearest'});",
		        saveButton
		    );	
		wait.until(ExpectedConditions.elementToBeClickable(saveButton));
		saveButton.click();	
	}
	
	public void updateLastName(String lastname)
	{
		waitForFormLoader();
		wait.until(ExpectedConditions.invisibilityOfElementLocated(By.cssSelector(".oxd-loading-spinner")));
		wait.until(ExpectedConditions.visibilityOf(empLastName));
		empLastName.click();
		empLastName.sendKeys(Keys.CONTROL, "a");
		empLastName.sendKeys(Keys.BACK_SPACE);
		empLastName.sendKeys(lastname);
	}
	
	public void updateEmployeeId(String employeeId)
	{
		waitForFormLoader();
		wait.until(ExpectedConditions.invisibilityOfElementLocated(By.cssSelector(".oxd-loading-spinner")));
		wait.until(ExpectedConditions.visibilityOf(empId));
		empId.click();
		empId.sendKeys(Keys.CONTROL, "a");
		empId.sendKeys(Keys.BACK_SPACE);
		empId.sendKeys(employeeId);
		logger.info("EmployeeId field updated as " , employeeId);
	}
	
	public String checkMandatoryForFirstName()
	{
		wait.until(ExpectedConditions.invisibilityOfElementLocated(By.cssSelector(".oxd-loading-spinner")));
		//wait.until(ExpectedConditions.visibilityOf(empFirstName));
		 By firstNameLocator = By.xpath("//input[@name='firstName']");

		    // Wait until First Name field is visible
		    WebElement firstName = wait.until(
		        ExpectedConditions.visibilityOfElementLocated(firstNameLocator)
		    );
		    firstName.click();
		    firstName.sendKeys(Keys.CONTROL, "a");
		    firstName.sendKeys(Keys.BACK_SPACE);
		    wait.until(
		            ExpectedConditions.visibilityOf(firstNameMandatoryText)
		        );

		return firstNameMandatoryText.getText();		
	}
	
	public String getemployeeFirstName()
	{
		wait.until(ExpectedConditions.invisibilityOfElementLocated(By.cssSelector(".oxd-loading-spinner")));
		By empFirstNamelocator = By.xpath("//input[@name='firstName']");
		WebElement empname = wait.until(ExpectedConditions.visibilityOfElementLocated(empFirstNamelocator));
		//wait.until(ExpectedConditions.visibilityOf(empFirstName));
		return empname.getDomProperty("value");
	}
	
	public String getemployeeLastName()
	{
		empLastName.click();
		return empLastName.getDomProperty("value");
	}
	
	public String verifySuccessMessage()
	{
		By successfullyUpdatedText = By.xpath("//*[contains(@class,'oxd-text oxd-text--p oxd-text--toast-message oxd-toast-content-text')]");
		return wait.until(ExpectedConditions.visibilityOfElementLocated(successfullyUpdatedText)).getText();
	}
}