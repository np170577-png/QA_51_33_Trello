package pages;

import dto.User;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.pagefactory.AjaxElementLocatorFactory;

public class LoginPage extends BasePage {
    public LoginPage(WebDriver driver) {
        PageFactory.initElements(new AjaxElementLocatorFactory
                (driver, 10), this);
    }

    @FindBy(xpath = "//input[@name='username']")
    WebElement inputEmail;

    @FindBy(xpath = "//button[@id='login-submit']")
    WebElement btnContinue;

    @FindBy(id = "password")
    WebElement inputPassword;

    @FindBy(id = "login-submit")
    WebElement btnSubmit;

    @FindBy(id = "signup-submit")
    WebElement btnSignUp;

    @FindBy(xpath = "//*[@data-testid='form-error--content']")
    WebElement resetPasswordAllert;

    @FindBy(id = "username-uid1-error")
    WebElement errorEmailAlert;

    @FindBy(id="password-error")
    WebElement errorPswAlert;

    public void login(User user) {
        inputEmail.sendKeys(user.getEmail());
        btnContinue.click();
        //pause(5);
        clickWait(inputPassword);
        inputPassword.sendKeys(user.getPassword());
        btnSubmit.click();
    }

    public boolean isEmailWrong(User user) {
        inputEmail.sendKeys(user.getEmail());
        btnContinue.click();
        btnSignUp.isDisplayed();
        return true;
    }

    public boolean isPswWrong(User user) {
        inputEmail.sendKeys(user.getEmail());
        btnContinue.click();
        clickWait(inputPassword);
        inputPassword.sendKeys(user.getPassword());
        btnSubmit.click();
        resetPasswordAllert.isDisplayed();
        return true;
    }

    public boolean isEmailEmpty() {
        btnContinue.click();
        errorEmailAlert.isDisplayed();
        return true;
    }

    public boolean isPswEmpty(User user){
        inputEmail.sendKeys(user.getEmail());
        btnContinue.click();
        clickWait(inputPassword);
        btnSubmit.click();
        errorPswAlert.isDisplayed();
        return true;
    }

    public String getEmailAlertText(){
       return errorEmailAlert.getText();
    }

    public String getPswAlertText() {
        return errorPswAlert.getText();
    }
    public String getResetPswAlertText(){
        return resetPasswordAllert.getText();
    }
}