package utils;

import java.util.Properties;

public class configLoader {
	private final Properties properties;
	private static configLoader configload;
	
	private configLoader() {
		properties = PropertyUtils.propertyLoader("src/main/resources/config.property");
	}
	
	public static configLoader getInstance() {
		if(configload == null) {
			configload = new configLoader();
		}
		return configload;
	}
	
	public String getRefreshToken() {
		String prop = properties.getProperty("refreshToken");
		System.out.println("Refresh token exists: " +
	            (prop != null && !prop.trim().isEmpty()));
		if(prop != null && !prop.trim().isEmpty()) 
			return prop;
		else
			throw new RuntimeException("Property Refresh token is not specified in file");
	}
	
	
}
