
package com.example.stepdefinitions;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;

import com.example.pages.HomePage;
import com.example.utils.DriverFactory;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class AddToCartSteps {

	private WebDriver driver;
	private HomePage homePage;

	public AddToCartSteps() {

		this.driver = DriverFactory.getDriver();
		this.homePage = new HomePage(driver);
	}

	@Then("user added a product to cart")
	public void user_added_a_product_to_cart() {

		homePage.clickOnaddtoCartButton();
	}

	@When("user added a product to cart and observed the product name")
	public void user_added_a_product_to_cart_and_observed_the_product_name() {

		homePage.clickOnaddtoCartButton();
	}

	@When("user clicks on cart icon on the top")
	public void user_clicks_on_cart_icon_on_the_top() {

		homePage.clickOnCartIconOnTop();
		System.out.println("Current URL: " + driver.getCurrentUrl());
		System.out.println("Page title: " + driver.getTitle());
	}

	@Then("the added product should be visible in the cart")
	public void the_added_product_should_be_visible_in_the_cart() {

		String actualProductName = homePage.getProductNameVisibleUnderCart();

		Assert.assertEquals(actualProductName, "Sauce Labs Backpack");

		System.out.println("Product successfully added: " + actualProductName);
	}
}
