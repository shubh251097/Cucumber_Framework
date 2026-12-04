
package com.example.utils;

import java.util.Map;

import org.openqa.selenium.By;

public class LocatorUtil {

	public static Map<String, Map<String, String>> loadLocators(String filePath) {
		return YamlReader.readYaml(filePath);
	}

	public static By getLocator(Map<String, Map<String, String>> locators, String elementName) {

		if (locators == null) {
			throw new IllegalStateException("Locators map is null. YAML file may not be loaded.");
		}

		Map<String, String> locatorMap = locators.get(elementName);

		if (locatorMap == null) {
			throw new IllegalArgumentException("Element not found in YAML: " + elementName);
		}

		String type = locatorMap.get("type");
		String value = locatorMap.get("value");

		if (type == null || value == null) {
			throw new IllegalArgumentException("Invalid locator configuration for: " + elementName);
		}

		switch (type) {
		case "id":
			return By.id(value);
		case "name":
			return By.name(value);
		case "css":
			return By.cssSelector(value);
		case "xpath":
			return By.xpath(value);
		case "className":
			return By.className(value);
		case "tagName":
			return By.tagName(value);
		case "linkText":
			return By.linkText(value);
		case "partialLinkText":
			return By.partialLinkText(value);
		default:
			throw new IllegalArgumentException("Locator type not supported: " + type);
		}
	}
}
