package runners;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(features = { 
        "./src/test/resources/Features/login.feature",
        "./src/test/resources/Features/city.feature",
        "./src/test/resources/Features/movie.feature",
        "./src/test/resources/Features/giftcard.feature",
    }, 
     
				glue = { "stepDefinitions", "hooks" },
//				dryRun = true,
//				tags = "@UpcomingMovies",
				plugin = { "pretty", "html:reports/cucumber.html","json:reports/cucumber.json" }, 
				monochrome = true
				)
public class TestRunner extends AbstractTestNGCucumberTests {
}