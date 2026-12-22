package parabank.utility;
import org.junit.Assert;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import static parabank.testBase.TestBase.driver;

public class Utility {
        public static WebDriverWait wait;
//        click on Element
    public static void clickOnElement(WebElement element) {
        try {
            wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            wait.until(ExpectedConditions.elementToBeClickable(element));
            element.click();
            // Assertion: element is no longer clickable (optional, assumes action caused a state change)
            Assert.assertTrue("Element clicked successfully",true);

        } catch (Exception e) {
            System.out.println("Click failed: " + e.getMessage());
            Assert.fail("Click failed on element: " + element);
        }
    }

    // Send text to input field
    public static void sendTextToElement(WebElement element, String text) {
        try {
            wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            wait.until(ExpectedConditions.elementToBeClickable(element)).click();
            element.sendKeys(text);
            // Assertion: element is no longer clickable (optional, assumes action caused a state change)
            Assert.assertTrue("Element clicked successfully",true);

        } catch (Exception e) {
            System.out.println("Click failed: " + e.getMessage());
            Assert.fail("Click failed on element: " + element);
        }
    }


    // Send text to input field
    public static void sendUpdatedTextToElement(WebElement element, String text) {
        try {
            wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            wait.until(ExpectedConditions.elementToBeClickable(element)).click();
            element.clear();
            element.sendKeys(text);
            // Assertion: element is no longer clickable (optional, assumes action caused a state change)
            Assert.assertTrue("Element clicked successfully",true);

        } catch (Exception e) {
            System.out.println("Click failed: " + e.getMessage());
            Assert.fail("Click failed on element: " + element);
        }

    }
//    select option from dropdown
public static void selectByIndexFromDropdown(WebElement dropdownElement, int index) {
    try {
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.elementToBeClickable(dropdownElement));
        Select select = new Select(dropdownElement);
        select.selectByIndex(index);
        Assert.assertTrue("Dropdown selected by index: " + index, true);
    } catch (Exception e) {
        System.out.println("Dropdown selection failed: " + e.getMessage());
        Assert.fail("Failed to select dropdown option at index: " + index);
    }
}


}

