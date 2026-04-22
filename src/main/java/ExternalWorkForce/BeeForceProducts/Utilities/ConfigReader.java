package ExternalWorkForce.BeeForceProducts.Utilities;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.ObjectInputFilter.Config;
import java.util.Properties;

public class ConfigReader {
	private Properties properties;

	public ConfigReader() {
		loadProperties();
	}
	private void loadProperties() {
		try (FileInputStream fis = new FileInputStream("src/test/resources/Global.properties")) {
			properties = new Properties();
			properties.load(fis);
		} catch (IOException e) {
			e.printStackTrace();
			System.exit(1);
		}
	}

	public String getProperty(String key) {
		String value = properties.getProperty(key);
		if (value == null) {
			throw new RuntimeException("Property '" + key + "' is not specified in the Global.properties file.");
		}
		return value.trim();
	}

	public String getBrowser() {
		String browser = properties.getProperty("browser");
		return browser;
	}
public String geturl() {
	String url = properties.getProperty("url");
	return url;
	

}
	public String getcontractorUsername() {

		String username = properties.getProperty("contractorUsername");
		return username;
	}

	public String getcontractorPassword() {
		String password = properties.getProperty("contractorPassword");
		return password;
	}

	

	public boolean loginWithCaptchaCode() {
		String username = properties.getProperty("loginWithCaptcha");
		return Boolean.parseBoolean(username);
	}
	 public String getinvalidcontractorUsername() {
	        String value = properties.getProperty("invalidUsername");
	        if (value == null || value.isEmpty())
	            throw new RuntimeException("Property 'invalidUsername' is missing in Global.properties");
	        return value;
	    }

	    public String getinvalidcontractorPassword() {
	        String value = properties.getProperty("invalidPassword");
	        if (value == null || value.isEmpty())
	            throw new RuntimeException("Property 'invalidPassword' is missing in Global.properties");
	        return value;
	    }
	    public String getInvalidAadhars() {
	        String value = properties.getProperty("invalid.aadhars");
	        if (value == null || value.isEmpty())
	            throw new RuntimeException("Property 'invalid.aadhars' is missing in Global.properties");
	        return value.trim();
	    }

	    public String getInvalidPhones() {
	        String value = properties.getProperty("invalid.phones");
	        if (value == null || value.isEmpty())
	            throw new RuntimeException("Property 'invalid.phones' is missing in Global.properties");
	        return value.trim();
	    }
	}
	

