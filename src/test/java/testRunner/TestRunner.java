
package testRunner;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import org.junit.runner.RunWith;

@RunWith(Cucumber.class)
@CucumberOptions(
        features= "src//main//java//parabank//features",               //path of feature file
        glue={"parabank/stepDefinition","parabank/hooks"}  ,           //path of step definition
        plugin = {"io.qameta.allure.cucumber7jvm.AllureCucumber7Jvm"}  //allure plugin for report
)
public class TestRunner {

}
