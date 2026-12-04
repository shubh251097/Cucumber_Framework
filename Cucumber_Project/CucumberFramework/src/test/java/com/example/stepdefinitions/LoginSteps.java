
package com.example.stepdefinitions;

import static org.junit.Assert.assertTrue;

import org.openqa.selenium.WebDriver;

import com.example.pages.LoginPage;
import com.example.utils.DriverFactory;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class LoginSteps {

	private WebDriver driver;
	private LoginPage loginPage;

	public LoginSteps() {

		this.driver = DriverFactory.getDriver();
		this.loginPage = new LoginPage(driver);
	}

	@Given("user is on login page")
	public void user_is_on_login_page() {

		driver.get("https://www.saucedemo.com/");
		driver.manage().deleteAllCookies();
		driver.manage().window().maximize();
	}

	@When("user enters valid credentials")
	public void user_enters_valid_credentials() throws InterruptedException {

		loginPage.enterUsername("standard_user");
		Thread.sleep(3000);

		loginPage.enterPassword("secret_sauce");
		Thread.sleep(3000);

		loginPage.clickOnLoginButton();
		Thread.sleep(3000);
	}

	@Then("user is navigated to the home page")
	public void user_is_navigated_to_home_page() {

		assertTrue(loginPage.homePageDisplayed());
	}

	@When("user enters invalid username")
	public void user_enters_invalid_username() {

		loginPage.enterUsername("standard_12345");
	}

	@When("user enters valid password")
	public void user_enters_valid_password() {

		loginPage.enterPassword("secret_sauce");
	}

	@Then("error message should be displayed")
	public void error_message_should_be_displayed() {
		System.out.println("Invalid username or password");

		driver.quit();
	}
}
