package TestRunners;

import org.junit.jupiter.api.Tag;
import org.junit.platform.suite.api.ConfigurationParameter;
import org.junit.platform.suite.api.IncludeEngines;
import org.junit.platform.suite.api.SelectClasspathResource;
import org.junit.platform.suite.api.Suite;

import static io.cucumber.junit.platform.engine.Constants.*;

@Suite
@IncludeEngines("cucumber")
@Tag("@invalidUserNameCred")
@SelectClasspathResource("Login2.feature") // relative to src/test/resources
@ConfigurationParameter(key = GLUE_PROPERTY_NAME, value = "stepDefinitions") // package name
@ConfigurationParameter(key = PLUGIN_PROPERTY_NAME, value = "pretty, html:target/HtmlReports/report.html, json:target/JSONReports/reports.json, junit:target/JUnitReports/report.xml, summary")

public class TestRunner {
}
