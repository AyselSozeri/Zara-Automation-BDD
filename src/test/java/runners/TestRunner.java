package runners;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
import org.testng.annotations.DataProvider;


@CucumberOptions(
        features = "src/test/resources/features",
        glue = {"steps" , "hooks"},
        plugin = {"pretty", "utils.StepEventListener" },//, "html:target/cucumber-report.html"},
        monochrome = true
)

public class TestRunner extends AbstractTestNGCucumberTests {
    @Override
    @DataProvider(parallel = true)   // <- Senaryo/Examples satırı bazında paralel
    public Object[][] scenarios() {
        return super.scenarios();
    }
}
