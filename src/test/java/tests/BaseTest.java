package tests;

import java.io.FileInputStream;
import java.util.Properties;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import drivers.DriverFactory;
import drivers.DriverManager;

public class BaseTest {

    protected Properties properties;

    @BeforeMethod
    public void setUp() {
        try {
            properties = new Properties();
            FileInputStream fs = new FileInputStream(
                    System.getProperty("user.dir") + "/src/main/resources/config.properties");
            properties.load(fs);

            String browser = properties.getProperty("browser");
            String url = properties.getProperty("url");

            System.out.println("Browser from config: " + browser);
            System.out.println("URL from config: " + url);

            WebDriver driver = DriverFactory.createDriver(browser);
            DriverManager.setDriver(driver);
            driver.get(url);

        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException("Setup failed!");
        }
    }

    @AfterMethod
    public void tearDown() {
        DriverManager.removeDriver();
    }
}
