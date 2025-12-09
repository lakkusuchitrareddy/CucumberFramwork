package Runner;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

import org.junit.runner.RunWith;

@RunWith(Cucumber.class)
@CucumberOptions(
        features = "src/test/resources/features/signup.feature",
        glue = {"stepDefination"},
        plugin = {"pretty","html:target/CucumberReports.html"},
        tags = "@Tc-02"
)

public class TestRunner {

}
