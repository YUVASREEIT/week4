package testRunner;

import io.cucumber.testng.CucumberOptions;
import io.cucumber.testng.AbstractTestNGCucumberTests;

@CucumberOptions(
    features = "src/test/java/feature/github.feature",
    glue = "stepDefinition",
    plugin = {"pretty", "html:target/report.html"},
    monochrome = true
)

public class test_runner extends AbstractTestNGCucumberTests {
}