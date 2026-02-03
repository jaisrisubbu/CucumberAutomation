package Testrunner;

import org.junit.runner.RunWith;
import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(
    features="src/test/java/features/cart.feature",
    glue={"StepsDefinition","hooks"},
    dryRun=false,
    monochrome=true
//    plugin={"pretty","rerun:target/failed_scenarios.txt" }
//    tags="@E2E"
)
public class Runner1 {

}
