package stepdefination;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import junit.framework.Assert;

public class TestCase {
	WebDriver driver;
	@Given("the user is on the login page")
	public void the_user_is_on_the_login_page() {
		 driver = new ChromeDriver();
		 driver.manage().window().maximize();
		 driver.get("https://practicetestautomation.com/practice-test-login/");
	}

	@When("the user enters username {string}")
	public void the_user_enters_username(String string) {
		driver.findElement(By.id("username")).sendKeys("incorrectUser");
	    
	}

	@When("the user enters password {string}")
	public void the_user_enters_password(String string) {
		driver.findElement(By.id("password")).sendKeys("Password123");
	    
	}

	@When("the user clicks on the Submit button")
	public void the_user_clicks_on_the_submit_button() {
		driver.findElement(By.xpath("//button[@id='submit']")).click();
	   
	}

	@Then("an error message should be displayed")
	public void an_error_message_should_be_displayed() {
	   boolean isDisplayed = driver.findElement(By.id("error")).isDisplayed();
	   Assert.assertTrue("Error message is NOT displayed", isDisplayed);
	}

	@Then("the error message should be {string}")
	public void the_error_message_should_be(String string) {
		 String actualMessage = driver.findElement(By.id("error")).getText();
		 Assert.assertEquals("Error message text mismatch", string , actualMessage);
		
		 driver.quit();

	    
	}

}
