
package utilities;

import java.io.FileInputStream;
import java.util.Properties;

public class ConfigReader {

    private Properties prop;

    public ConfigReader() {

        try {

            prop = new Properties();

            FileInputStream fis =
                    new FileInputStream(
                    "src/test/resources/config.properties");

            prop.load(fis);

        } catch (Exception e) {

            e.printStackTrace();
        }
    }

    public String getUrl() {

        return prop.getProperty("url");
    }

    public String getBrowser() {

        return prop.getProperty("browser");
    }

    public String getUsername() {

        return prop.getProperty("username");
    }

    public String getPassword() {

        return prop.getProperty("password");
    }
}

