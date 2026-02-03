package StepsDefinition;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;

public class Step1 {
	
	public WebDriver driver;
	
	@Given("User should open the application")
	public void user_should_open_the_application() {
	   driver=new ChromeDriver();
	   driver.manage().window().maximize();
	   driver.get("https://rahulshettyacademy.com/seleniumPractise/#/");
	}
	@Given("User should search the {string} on the textfield")
	public void user_should_search_the_on_the_textfield(String book) {
	   WebElement a=driver.findElement(By.xpath("//input[@type='search']"));
	   a.sendKeys(book);
	}
	@Given("User should click on the search icon")
	public void user_should_click_on_the_search_icon() {
		WebElement b=driver.findElement(By.xpath("//button[@type='submit']"));
		   b.click();
	}
	@Given("User should click on the add to cart button")
	public void user_should_click_on_the_add_to_cart_button() {
		WebElement c=driver.findElement(By.xpath("//button[text()='ADD TO CART']"));
		   c.click();
	}
	@Then("Book should be updated in the cart page")
	public void book_should_be_updated_in_the_cart_page() {
	   System.out.println("Updated successfully");
	}

}
