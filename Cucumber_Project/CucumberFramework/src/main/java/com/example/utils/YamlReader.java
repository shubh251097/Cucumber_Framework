
package com.example.utils;

import java.io.InputStream;
import java.util.Map;

import org.yaml.snakeyaml.Yaml;

public class YamlReader {

	public static Map<String, Map<String, String>> readYaml(String filePath) {

		Yaml yaml = new Yaml();

		try (InputStream inputStream = YamlReader.class.getClassLoader().getResourceAsStream(filePath)) {

			if (inputStream == null) {
				throw new RuntimeException("YAML file not found in classpath: " + filePath);
			}

			Map<String, Map<String, String>> data = yaml.load(inputStream);

			if (data == null) {
				throw new RuntimeException("YAML file is empty: " + filePath);
			}

			return data;

		} catch (Exception e) {
			throw new RuntimeException("Failed to load YAML file: " + filePath, e);
		}
	}
}
