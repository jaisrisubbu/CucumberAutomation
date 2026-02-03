package hooks;

import java.net.URI;
import java.util.Collection;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;

public class Hooks {
    static WebDriver driver;
	@Before
	public void beforeScenario(Scenario type) {
		String name=type.getName();   //getname
		System.out.println(name);
		
		String id=type.getId();  //getid
		System.out.println(id);
		
		Integer line=type.getLine();   //getline (Returns when the scenario starts)
		System.out.println(line);
		
		Collection <String> tags=type.getSourceTagNames();  //gettagsname
		for(String t:tags) {
			System.out.println(t);
		}
			}
	
		
	@After
	public void afterScenario(Scenario type1) {
		boolean name1=type1.isFailed();     //isfailed
		System.out.println(name1);
		
		URI uri=type1.getUri();
		System.out.println(uri);
		
	}
	
	
}
