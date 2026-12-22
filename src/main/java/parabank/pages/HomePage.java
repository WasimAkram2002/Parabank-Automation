package parabank.pages;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;
import parabank.testBase.TestBase;
import parabank.utility.Utility;
import java.io.IOException;

//all the web element will be here
//page factory will be here

public class HomePage extends TestBase {

    public  HomePage() throws IOException{
      super();
        PageFactory.initElements(driver, this);

    }
    // WebElements using Page Factory
//    Clicking on Register Button
    @FindBy(xpath = "//p//a[text()='Register']")
    WebElement registerLink;
    public void clickOnRegister() {
        Utility.clickOnElement(registerLink);
    }


//    Enter all details in Register Page
     @FindBy(xpath = "//input[@id='customer.firstName']")
     WebElement firstName;
     public void enterFirstName() {
        Utility.sendTextToElement(firstName,"Arka");
    }

    @FindBy(xpath = "//input[@id='customer.lastName']")
    WebElement lastName;
    public void enterLastName() {
        Utility.sendTextToElement(lastName,"Deep");
    }

    @FindBy(xpath = "//input[@id='customer.address.street']")
    WebElement address;
    public void enterAddress() {
        Utility.sendTextToElement(address,"Street123");
    }

    @FindBy(xpath = "//input[@id='customer.address.city']")
    WebElement city;
    public void enterCity() {
        Utility.sendTextToElement(city, "Kolkata");
    }

    @FindBy(xpath = "//input[@id='customer.address.state']")
    WebElement state;
    public void enterState() {
        Utility.sendTextToElement(state, "West Bengal");
    }

    @FindBy(xpath = "//input[@id='customer.address.zipCode']")
    WebElement zipCode;
    public void enterZipCode() {
        Utility.sendTextToElement(zipCode, "700156");
    }

    @FindBy(xpath = "//input[@id='customer.phoneNumber']")
    WebElement phoneNumber;
    public void enterPhoneNumber() {
        Utility.sendTextToElement(phoneNumber, "9987654424");
    }

    @FindBy(xpath = "//input[@id='customer.ssn']")
    WebElement ssn;
    public void enterSSN() {
        Utility.sendTextToElement(ssn, "123456789");
    }

    @FindBy(xpath = "//input[@id='customer.username']")
    WebElement username;
    public void enterUsername() {
        String uniqueUserName = "Akram"+System.currentTimeMillis();
        Utility.sendTextToElement(username, uniqueUserName);
    }

    @FindBy(xpath = "//input[@id='customer.password']")
    WebElement password;
    public void enterPassword() {
        Utility.sendTextToElement(password, "Deep@123");
    }

    @FindBy(xpath = "//input[@id='repeatedPassword']")
    WebElement repeatedPassword;
    public void enterRepeatedPassword() {
        Utility.sendTextToElement(repeatedPassword, "Deep@123");
    }

    @FindBy(xpath = "//input[@value='Register']")
    WebElement registerButton;
    public void clickRegisterButton() {
        Utility.clickOnElement(registerButton);
    }


//    Update all the details in Registration Form
    @FindBy(xpath = "//li//a[text()='Update Contact Info']")
    WebElement updateProfileInfo;
    public void updateProfileInfo()
    {
        Utility.clickOnElement(updateProfileInfo);
    }

//    First Name
    public void updateFirstName() {
        Utility.sendUpdatedTextToElement(firstName, "Sam");
    }

    // Last Name
    public void updateLastName() {
        Utility.sendUpdatedTextToElement(lastName, "William");
    }

    // Street Address
    public void updateAddress() {
        Utility.sendUpdatedTextToElement(address, "MG Road");
    }

    // City
    public void updateCity() {
        Utility.sendUpdatedTextToElement(city, "Kochi");
    }

    // State
    public void updateState() {
        Utility.sendUpdatedTextToElement(state, "Kerala");
    }

    // Zip Code
    public void updateZipCode() {
        Utility.sendUpdatedTextToElement(zipCode, "825301");
    }

    // Phone Number
    public void updatePhoneNumber() {
        Utility.sendUpdatedTextToElement(phoneNumber, "9987654420");
    }

//    // Click "Update Profile" Button
    @FindBy(xpath = "//input[@value='Update Profile']")
    WebElement updateProfileButton;
    public void updateProfileButton() {
        Utility.clickOnElement(updateProfileButton);
    }

// Click on Request Loan
    @FindBy(xpath = "//a[text()='Request Loan']")
    WebElement requestLoanLink;
    public void clickOnRequestLoan() {
        Utility.clickOnElement(requestLoanLink);
    }

//    Enter all fields in loan form
    // Enter Amount
    @FindBy(xpath = "//input[@id='amount']")
    WebElement loanAmountField;
    public void enterLoanAmount() {
        Utility.sendTextToElement(loanAmountField, "1000");
    }

    // Enter Down Payment
    @FindBy(xpath = "//input[@id='downPayment']")
    WebElement downPaymentField;
    public void enterDownPayment() {
        Utility.sendTextToElement(downPaymentField, "1000");
    }

    // Select From Account Dropdown
    @FindBy(xpath = "//select[@id='fromAccountId']")
    WebElement fromAccountDropdown;
    public void selectFromAccount() {
        Utility.selectByIndexFromDropdown(fromAccountDropdown, 0);
    }

    // Click on "Apply Now"
    @FindBy(xpath = "//input[@value='Apply Now']")
    WebElement applyNowButton;
    public void clickOnApplyNow() {
        Utility.clickOnElement(applyNowButton);
    }

    // Click on "Log Out"
    @FindBy(xpath = "//a[text()='Log Out']")
    WebElement logoutLink;
    public void clickOnLogout() {
        Utility.clickOnElement(logoutLink);
    }
}

