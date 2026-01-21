 package Runner;

import org.junit.runner.RunWith;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(tags="@task2",dryRun=false, publish=true,features="src/test/resources/Feature",glue = {"Steps"},
plugin = {
        "pretty",
        "html:target/cucumber-reports.html",
        "json:target/cucumber.json"
},
monochrome = true)


public class TestRunnerClass {
		


}

