package runner;
import org.junit.runner.RunWith;
import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
@RunWith(Cucumber.class)
@CucumberOptions(
        features = "src/test/resources/features",
        glue = {"steps", "hook"},
        plugin = {"pretty",
                  "io.qameta.allure.cucumber7jvm.AllureCucumber7Jvm",
                  "json:target/cucumber-report.json",
                  "junit:target/cucumber-report.xml",
                  "html:target/cucumber-report.html"}

)
public class TestRunner {
}
