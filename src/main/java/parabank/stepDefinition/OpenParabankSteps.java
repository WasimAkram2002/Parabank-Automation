package parabank.stepDefinition;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import parabank.pages.HomePage;

import java.io.IOException;
//call all the methods of pages in stepDefintion

public class OpenParabankSteps {
    HomePage homePage;
    public OpenParabankSteps() throws IOException {
        homePage=new HomePage();
    }

    @Given("Navigate to website")
    public void navigateToWebsite() {
        System.out.println("✅Browser is launched via Hook and navigated to URL...");
    }

    @Then("Click on Register")
    public void clickOnRegister() throws IOException {
        System.out.println("✅Clicking on Register button...");
        homePage.clickOnRegister();
    }


    @Then("Enter all details and click Register")
    public void enterAllDetailsAndClickRegister() {
        System.out.println("✅Entering details in Register form...");
        homePage.enterFirstName();
        homePage.enterLastName();
        homePage.enterAddress();
        homePage.enterCity();
        homePage.enterState();
        homePage.enterZipCode();
        homePage.enterPhoneNumber();
        homePage.enterSSN();
        homePage.enterUsername();
        homePage.enterPassword();
        homePage.enterRepeatedPassword();
        homePage.clickRegisterButton();

    }

    @Then("Click on Update Contact Info")
    public void clickOnUpdateContactInfo() {
        System.out.println("✅Clicking in Update Contact Info...");
        homePage.updateProfileInfo();
        
    }

    @Then("Update all details and save")
    public void updateAllDetailsAndSave() {
        System.out.println("✅Updating all details and saving...");
        homePage.updateFirstName();
        homePage.updateLastName();
        homePage.updateAddress();
        homePage.updateCity();
        homePage.updateState();
        homePage.updateZipCode();
        homePage.updatePhoneNumber();
        homePage.updateProfileButton();
    }

    @Then("Click on Request Loan")
    public void clickOnRequestLoan() {
        System.out.println("✅Clicking on Request Loan...");
        homePage.clickOnRequestLoan();
    }

    @Then("Enter loan details and apply")
    public void enterLoanDetailsAndApply() {
        System.out.println("✅Entering loan details and applying...");
        homePage.enterLoanAmount();
        homePage.enterDownPayment();
        homePage.selectFromAccount();
        homePage.clickOnApplyNow();
    }

    @Then("Logout")
    public void logout() {
        homePage.clickOnLogout();
        System.out.println("✅User successfully logout...");
    }
}
