package runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
        features = "C:/Users/yash.gangwar1/eclipse-workspace/cucumber_hooks/resources/features",
        glue = "stepdefs",
        plugin = {"pretty", "html:target/report.html"},
        monochrome = true
)
public class CucumberTestNGRunner extends AbstractTestNGCucumberTests {
}
