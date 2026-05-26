package tests;

import dto.Board;
import dto.User;
import manager.AppManager;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.BoardsPage;
import pages.HomePage;
import pages.LoginPage;

import static utils.PropertiesReader.getProperty;

public class BoardsTests extends AppManager {
    @BeforeMethod
    public void login(){

            User user= User.builder()
                    .email(getProperty("base.properties", "email"))
                    .password(getProperty("base.properties", "password"))
                    .build();
            new HomePage(getDriver()).clickBtnLogin();
            new LoginPage(getDriver()).login(user);
    }

    @Test
    public void createBoardPositive(){
        Board board = Board.builder().boardTitle("Anna").build();
        BoardsPage boardsPage =new BoardsPage(getDriver());
        boardsPage.createNewBoard(board);
    }
}
