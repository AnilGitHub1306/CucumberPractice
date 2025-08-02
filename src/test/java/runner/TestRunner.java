package runner;

import org.junit.runner.RunWith;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith (Cucumber.class)
@CucumberOptions(
				features= {"Features"},
				glue={"stepDefinations","hooks"},
				dryRun= false,
				monochrome=false,
				plugin= {"pretty","html:target/CucumberhtmlReport.html",
						"json:target/CucumberjsonReport.json"}
				
				)
public class TestRunner  
{
}
