package base;

import java.io.InputStream;
import java.util.Properties;

public class ConfigLoader {

	private static Properties properties;

	private ConfigLoader() {
	}

	private static void loadProperties() {
		try {
			properties = new Properties();

			InputStream is = ConfigLoader.class.getClassLoader().getResourceAsStream("config/config.properties");

			if (is == null) {
				throw new RuntimeException("config.properties not found in resources");
			}

			properties.load(is);

		} catch (Exception e) {
			throw new RuntimeException("Failed to load config.properties", e);
		}
	}

	public static String get(String key) {
		if (properties == null) {
			loadProperties();
		}
		return properties.getProperty(key);
	}
}
