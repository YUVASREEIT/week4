package testRunner;



import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
        features = "src/test/java/feature",
        glue = "stepDefinition",
        tags="@multi",
        plugin = {"pretty", "html:target/report2.html"},
        monochrome = true
)


public class multiple_datatable extends AbstractTestNGCucumberTests{

}
