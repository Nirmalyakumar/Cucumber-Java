package stepdefination;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class TestCaseDesignStep {
	WebDriver driver;
	@Given("User should open Chrome Browser")
	public void user_should_open_chrome_browser() {
	    driver = new ChromeDriver();
	    driver.manage().window().maximize();
	}

	@When("User should Enter URL in Browser")
	public void user_should_enetr_url_in_browser() {
	    driver.get("https://practicetestautomation.com/practice-test-login/");
	}

	@When("User should navigate Home page")
	public void user_should_navigate_home_page() {
	   String HomePage = driver.getTitle();
	   System.out.println(HomePage);
	}

	@When("Enter Username and Password in Edit Box")
	public void enter_username_and_password_in_edit_box() {
	    driver.findElement(By.id("username")).sendKeys("student");
	    driver.findElement(By.id("password")).sendKeys("Password123");
	}

	@When("Click on Login PushButton")
	public void click_on_login_push_button() {
	    driver.findElement(By.xpath("//button[@id='submit']")).click();
	}

	@Then("Message Displayed Login Successfully")
	public void message_displayed_login_successfully() {
	   driver.quit();
	}
}