package runners;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import org.junit.runner.RunWith;

@RunWith(Cucumber.class)
@CucumberOptions(
        features = {"@target/failed_scenarios.txt"},   // <--- rerun only failed tests
        glue = {"stepDefinitions", "hooks"},
        plugin = {
                "pretty",
                "com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:",
//                "html:reports/rerun-report.html"   // <--- write again if re-fails
        }
//        monochrome = true
)
public class FailedRunner {
}