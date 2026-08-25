package base;

import exceptions.InvalidBrowserSelection;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import utils.PropertyReaderUtils;

import java.io.IOException;
import java.time.Duration;

import static constant.Browsers.*;
import static constant.Waits.PAGE_LOAD;

public class WebTestBase {

    public static WebDriver driver;
    public static void initialization() throws IOException {
        String browserName = PropertyReaderUtils.getPropertyValue("browser");
        if (browserName.equalsIgnoreCase(CHROME.getCode())){
            driver = new ChromeDriver();
        }else if (browserName.equalsIgnoreCase(FIREFOX.getCode())){
            driver = new FirefoxDriver();
        }else if (browserName.equalsIgnoreCase(EDGE.getCode())) {
            driver = new EdgeDriver();
        }else {
            throw new InvalidBrowserSelection("Please select correct browser" +
                    "Chrome, Firefox, Edge, Safari browsers are allowed only");
        }
        driver.get(PropertyReaderUtils.getPropertyValue("url"));
        driver.manage().window().maximize();
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(PAGE_LOAD.getCode()));
    }
}
