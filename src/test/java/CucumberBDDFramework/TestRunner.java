package CucumberBDDFramework;

import org.junit.runner.RunWith;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(
		features= {"src/test/resources/features"},
		glue= {"stepdefinition","MyHooks"},
		plugin= {"pretty","json:target/MyReports/report.json","html:target/MyReports/report.html"}
		)
public class TestRunner {

}
