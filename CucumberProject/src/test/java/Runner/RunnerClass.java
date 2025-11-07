package Runner;

import org.junit.runner.RunWith;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions
		(features = "src/test/resources/Features/OpenGoogle.feature", 
		glue = "StepDefinition",
		dryRun = false,    // dry run is ---Checks for missing step definitions without executing tests
		tags = {"@positive"}
		)  


public class RunnerClass {

}
