package runner;

import com.cc.automation.utils.TagManager;
import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import org.junit.Rule;
import org.junit.runner.RunWith;

import java.text.SimpleDateFormat;
import java.util.Date;

@RunWith(Cucumber.class)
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
        tags = "@search or @searchResult")
public class TestRunner {
    static {
        // Set cucumber tags only - remove ExtentReports system properties that interfere
        System.setProperty("cucumber.filter.tags", TagManager.getTags());

        // Set timestamp for reports
        String timestamp = new SimpleDateFormat("dd-MMM-yyyy_HH-mm-ss").format(new Date());
        System.setProperty("extent.report.timestamp", timestamp);
    }

}
