package pages;

import constant.Waits;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import utils.ExplicitWaitUtils;

public class LoginPage {

    public WebDriver driver;

    @FindBy(xpath = "//input[@data-id='inputUsername']")
    WebElement userNameTextBox;

    @FindBy(xpath = "//input[@data-id='inputPassword']")
    WebElement passwordTextBox;

    @FindBy(xpath = "//button[text()='Login']")
    WebElement LoginBtn;

    public LoginPage(WebDriver driver){
        this.driver = driver;
        PageFactory.initElements(driver,this);
    }

    public void setLogin(String username, String password){
        ExplicitWaitUtils.waitUntilElementToBeClickable(driver, userNameTextBox);
        userNameTextBox.sendKeys(username);

        ExplicitWaitUtils.waitUntilElementToBeClickable(driver, passwordTextBox);
        passwordTextBox.sendKeys(password);

        ExplicitWaitUtils.waitUntilElementToBeClickable(driver, LoginBtn);
        LoginBtn.click();

    }
}
