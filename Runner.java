package Testrunner;


import org.junit.runner.RunWith;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import io.cucumber.junit.CucumberOptions.SnippetType;

@RunWith(Cucumber.class)
@CucumberOptions (
		features= {"src/test/java/features/login.feature"}, //to set the path of feature file
		dryRun =!true,   //for mapping between the this run and step file
		glue="StepsDefinition",
		snippets=SnippetType.CAMELCASE
		
				
		)
public class Runner {

}
