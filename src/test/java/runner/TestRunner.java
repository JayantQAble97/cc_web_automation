package runner;

import com.cc.automation.hooks.RetryAnalyzer;
import com.cc.automation.utils.TagManager;
import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
import io.cucumber.testng.FeatureWrapper;
import io.cucumber.testng.PickleWrapper;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import java.text.SimpleDateFormat;
import java.util.Date;

@CucumberOptions(
        features = "src/test/resources/features",
        glue = {"com.cc.automation.stepdefinitions", "com.cc.automation.hooks"},
        plugin = {
                "pretty",
                "html:target/cucumber-reports/cucumber-html-report",
                "json:target/cucumber-reports/cucumber.json",
                "junit:target/cucumber-reports/cucumber.xml",
                "com.cc.automation.hooks.ExtentCucumberStepListener"
        },
        monochrome = true,
        tags = "@prodsanity")
public class TestRunner extends AbstractTestNGCucumberTests {

    static {
        String pipelineTags = System.getProperty("cucumber.filter.tags");
        if (pipelineTags == null || pipelineTags.isBlank()) {
            System.setProperty("cucumber.filter.tags", TagManager.getTags());
        }

        if (System.getProperty("extent.report.timestamp") == null) {
            String timestamp = new SimpleDateFormat("dd-MMM-yyyy_HH-mm-ss").format(new Date());
            System.setProperty("extent.report.timestamp", timestamp);
        }
    }

    @Override
    @DataProvider(parallel = false)
    public Object[][] scenarios() {
        return super.scenarios();
    }

    @Override
    @Test(
            groups = "cucumber",
            description = "Runs Cucumber Scenarios",
            dataProvider = "scenarios",
            retryAnalyzer = RetryAnalyzer.class,
            timeOut = 600000
    )
    public void runScenario(PickleWrapper pickleWrapper, FeatureWrapper featureWrapper) {
        super.runScenario(pickleWrapper, featureWrapper);
    }
}
