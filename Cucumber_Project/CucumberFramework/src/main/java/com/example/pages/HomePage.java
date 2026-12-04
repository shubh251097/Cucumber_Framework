
package com.example.pages;

import java.time.Duration;
import java.util.Map;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.example.utils.LocatorUtil;

public class HomePage {

	WebDriver driver;
	Map<String, Map<String, String>> locators;

	public HomePage(WebDriver driver) {

		this.driver = driver;

		this.locators = LocatorUtil.loadLocators("locators/HomePageLocators.yaml");
		System.out.println("Loaded YAML locators: " + locators.keySet());
	}

	private WebElement element(String locatorName) {

		return driver.findElement(LocatorUtil.getLocator(locators, locatorName));
	}

	public void clickOnaddtoCartButton() {
		element("addToCartButton").click();
	}

	public void clickOnCartIconOnTop() {
		element("cartIconOnTheTop").click();
	}

	public String getProductNameVisibleUnderCart() {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

		WebElement productName = wait.until(ExpectedConditions
				.visibilityOfElementLocated(LocatorUtil.getLocator(locators, "productNameVisibleUnderCart")));

		return productName.getText();
	}
}
