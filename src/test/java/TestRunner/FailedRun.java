package TestRunner;
import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
	features = { "@target/failedrerun.txt" },
	glue = "StepDefinition", 
	dryRun = false, 
	//tags = "@sanity", 
	monochrome = true, 
	plugin = {
		//"pretty", "html:target/cucumber-reports/reports_html.html" 
		//"pretty", "json:target/cucumber-reports/reports_json.json"
		"pretty", "com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:",
				"rerun:target/failedrerun.txt"}
	
		)

public class FailedRun extends AbstractTestNGCucumberTests{

}
