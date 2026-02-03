package StepsDefinition;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;

public class Rerunstep {
	
	public WebDriver driver;
	
	@Given("User should open the browser and enter the url")
	public void userShouldOpenTheBrowserAndEnterTheUrl() {
	    driver=new ChromeDriver();
	    driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
	}
//	@Given("User should enter the credentials for username and password text field")
//	public void userShouldEnterTheCredentialsForUsernameAndPasswordTextField() {
//
//	}
//	@When("User should enter the login button")
//	public void userShouldEnterTheLoginButton() {
//	 
//	}
//	@When("Failed Login should be attempted")
//	public void failedLoginShouldBeAttempted() {
//	    
//	}

}
