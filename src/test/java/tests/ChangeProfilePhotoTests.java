package tests;

import dto.Board;
import dto.User;
import manager.AppManager;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.AttlassianPage;
import pages.BoardsPage;
import pages.HomePage;
import pages.LoginPage;
import utils.RetryAnalyzer;

import java.util.ArrayList;
import java.util.List;

import static utils.PropertiesReader.getProperty;

public class ChangeProfilePhotoTests extends AppManager {
    BoardsPage boardsPage;

    @BeforeMethod
    public void loginCreateBoard() {

        User user = User.builder()
                .email(getProperty("base.properties", "email"))
                .password(getProperty("base.properties", "password"))
                .build();
        new HomePage(getDriver()).clickBtnLogin();
        new LoginPage(getDriver()).login(user);
        boardsPage = new BoardsPage(getDriver());
    }
@Test(retryAnalyzer = RetryAnalyzer.class)
    public void changeProfilePhotoPositiveTest(){
        boardsPage.openMyAccount();
        List<String> tabs = new ArrayList<>(getDriver().getWindowHandles());
    System.out.println(tabs);
    getDriver().switchTo().window(tabs.get(1));

    AttlassianPage attlassianPage = new AttlassianPage(getDriver());
    attlassianPage.changePhotoInMyAvatar("src/test/resources/zhivotnye_osminog.jpg");

    Assert.assertTrue(attlassianPage.validateMessage("Avatar added"));
    }

    @Test
    public void changeProfilePhotoWrongFormatTest(){
        boardsPage.openMyAccount();
        List<String> tabs = new ArrayList<>(getDriver().getWindowHandles());
        System.out.println(tabs);
        getDriver().switchTo().window(tabs.get(1));

        AttlassianPage attlassianPage = new AttlassianPage(getDriver());
        attlassianPage.changePhotoInMyAvatar("src/test/resources/Boards - Sheet1.csv");

        Assert.assertTrue(attlassianPage.validateWrongMessage("Upload a photo or select from some default options"));
    }
}
