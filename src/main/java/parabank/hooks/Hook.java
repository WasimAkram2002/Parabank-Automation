package parabank.hooks;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import io.qameta.allure.Allure;
import parabank.testBase.TestBase;

import java.io.ByteArrayInputStream;
import java.io.IOException;

public class Hook {

//    public class Hook extends TestBase
//    public Hook() throws IOException {
//    }

    @Before
    public void setUp() throws IOException {
        new TestBase();   //load config
        TestBase.launchBrowser();   // Initialize driver
    }

    @After
    public void tearDown(Scenario scenario) throws IOException, InterruptedException {
        if (scenario.isFailed()) {
            captureFailedScreenshot(scenario.getName());
        }
        TestBase.quitBrowser();
    }

    private void captureFailedScreenshot(String scenarioName) throws IOException {
        byte[] screenshot = TestBase.captureScreenshot(scenarioName);
        Allure.addAttachment("Failed Screenshot: " + scenarioName, new ByteArrayInputStream(screenshot));
    }
}