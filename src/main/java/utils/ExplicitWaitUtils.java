package utils;

import constant.Waits;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class ExplicitWaitUtils {

    public static WebDriverWait wait;

    public static void waitUntilElementToBeClickable(WebDriver driver, WebElement element){
        wait = new WebDriverWait(driver, Duration.ofSeconds(Waits.EXPLICIT_WAIT.getCode()));
        wait.until(ExpectedConditions.elementToBeClickable(element)).click();
    }


}
