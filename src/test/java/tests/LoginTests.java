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

        Assert.assertTrue(new LoginPage(getDriver()).isEmailWrong(user));

    }

    @Test
    public void loginNegativeWrongPassword() {
        User user = User.builder()
                .email(getProperty("base.properties", "email"))
                .password("asdf%lkg")
                .build();

        LoginPage loginPage =new LoginPage(getDriver());

        SoftAssert softAssert = new SoftAssert();

        softAssert.assertTrue(loginPage.isPswWrong(user));
        softAssert.assertTrue(loginPage.getResetPswAlertText()
                .contains("Incorrect email address and / or password."));
        softAssert.assertAll();
    }

    @Test
    public void loginNegativeEmptyEmail() {
        SoftAssert softAssert = new SoftAssert();
        LoginPage loginPage = new LoginPage(getDriver());
        softAssert.assertTrue(loginPage.isEmailEmpty());
        softAssert.assertEquals(loginPage.getEmailAlertText(), "Enter an email address");
        softAssert.assertAll();
    }

    @Test
    public void loginNegativeEmptyPsw() {
        User user = User.builder()
                .email(getProperty("base.properties", "email"))
                .build();

        SoftAssert softAssert = new SoftAssert();
        LoginPage loginPage = new LoginPage(getDriver());
        softAssert.assertTrue(loginPage.isPswEmpty(user));
        softAssert.assertTrue(loginPage.getPswAlertText()
                .contains("Enter your password"));
        softAssert.assertAll();

    }
}

