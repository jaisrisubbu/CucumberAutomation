package StepsDefinition;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class Step {

       WebDriver driver;
              
	
    @Given("User should navigate to the appliction")
    public void userNavigate() {
    	
    	driver =new ChromeDriver();
    	driver.get("https://www.facebook.com/");
    	driver.manage().window().maximize();
    	System.out.println("application opened");                     }

//    @Given("User enter the username as jaisri")
//    public void userEnterTheUsernameAsJaisri() {
//      driver.findElement(By.name("email")).sendKeys("jai");
//     System.out.println(driver.getTitle());
//    }
    
    @Given("User enter the username as {string}")               //parametarization
    public void userEnterTheUsernameAs(String username) {
    	driver.findElement(By.name("email")).sendKeys(username); 
    }

    @Given("User enter the password as pass123")
    public void userEnterThePasswordAsPass123() {
    	  driver.findElement(By.name("pass")).sendKeys("jais");     
    }

    @When("User should clicks on the login button from application page")
    public void userShouldClicksOnTheLoginButtonFromApplicationPage() {
       driver.findElement(By.name("login")).click();
    }

    @Then("Login should be success")
    public void loginShouldBeSuccess() {
       System.out.println("success");
    }
}
