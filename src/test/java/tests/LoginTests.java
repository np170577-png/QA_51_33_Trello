package tests;

import dto.User;
import lombok.extern.java.Log;
import manager.AppManager;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;
import pages.BoardsPage;
import pages.HomePage;
import pages.LoginPage;

import static utils.PropertiesReader.*;

public class LoginTests extends AppManager {

    SoftAssert softAssert = new SoftAssert();

    @BeforeMethod
    public void openLoginPage() {
        new HomePage(getDriver()).clickBtnLogin();
    }

    @Test
    public void loginPositiveTest() {
        User user = User.builder()
                .email(getProperty("base.properties", "email"))
                .password(getProperty("base.properties", "password"))
                .build();
        new LoginPage(getDriver()).login(user);
        Assert.assertTrue(new BoardsPage(getDriver()).validateUrl("boards"));
    }

    @Test
    public void loginNegativeWrongEmail() {
        User user = User.builder()
                .email("wrong789@gmail.com")
                .password(getProperty("base.properties", "password"))
                .build();
        new LoginPage(getDriver()).wrongEmail(user);

        Assert.assertTrue(new LoginPage(getDriver()).isBtnSignUpDisplayed());

    }

    @Test
    public void loginNegativeWrongPassword() {
        User user = User.builder()
                .email(getProperty("base.properties", "email"))
                .password("asdf%lkg")
                .build();

        LoginPage loginPage = new LoginPage(getDriver());
        loginPage.login(user);
        softAssert.assertTrue(loginPage.isBtnResetPswAlertDispayed());
        softAssert.assertTrue(loginPage.getResetPswAlertText()
                .contains("Incorrect email address and / or password."));
        softAssert.assertAll();
    }

    @Test
    public void loginNegativeEmptyEmail() {

        LoginPage loginPage = new LoginPage(getDriver());
        loginPage.emptyEmail();
        softAssert.assertTrue(loginPage.isEmailAllertDisplayed());
        softAssert.assertEquals(loginPage.getEmailAlertText(), "Enter an email address");
        softAssert.assertAll();
    }

    @Test
    public void loginNegativeEmptyPsw() {
        User user = User.builder()
                .email(getProperty("base.properties", "email"))
                .password("")
                .build();

        LoginPage loginPage = new LoginPage(getDriver());
        loginPage.login(user);
        softAssert.assertTrue(loginPage.isPswAllertDispalyed());
        softAssert.assertTrue(loginPage.getPswAlertText()
                .contains("Enter your password"));
        softAssert.assertAll();

    }
}

