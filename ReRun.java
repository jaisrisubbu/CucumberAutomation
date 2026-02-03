package Testrunner;

import org.junit.runner.RunWith;
import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(
    features = "src/test/java/features/Rerunfile.feature",
    glue = "StepsDefinition",
    monochrome = true,
    plugin = {
        "pretty",
        "rerun:src/test/java/rerun/failed_scenarios.txt"
    }
)
public class ReRun {
}
