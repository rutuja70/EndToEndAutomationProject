package utils;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ConfigReader {
	
	public static String getData(String key) throws IOException {
		FileInputStream fis = new FileInputStream(AutoConstants.propertyFilePath);
		Properties properties = new Properties();
		properties.load(fis);
		return properties.getProperty(key);
	}
	
}
