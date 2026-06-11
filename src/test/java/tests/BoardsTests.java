package tests;

import data_provider.DataProviderBoard;
import dto.Board;
import dto.User;
import manager.AppManager;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.BoardsPage;
import pages.HomePage;
import pages.LoginPage;
import pages.MyBoardPage;

import static utils.PropertiesReader.getProperty;

public class BoardsTests extends AppManager {
    @BeforeMethod
    public void login() {

        User user = User.builder()
                .email(getProperty("base.properties", "email"))
                .password(getProperty("base.properties", "password"))
                .build();
        new HomePage(getDriver()).clickBtnLogin();
        new LoginPage(getDriver()).login(user);
    }

    @Test
    public void createBoardPositive() {
        Board board = Board.builder().boardTitle("Anna").build();
        BoardsPage boardsPage = new BoardsPage(getDriver());
        boardsPage.createNewBoard(board);
        boardsPage.clickBtnCreate();

        Assert.assertTrue(new MyBoardPage(getDriver()).validateBoardName(board.getBoardTitle()));
    }

    @Test
    public void createBoardNegative_EmptyBoardTitle() {
        Board board = Board.builder().boardTitle("").build();
        BoardsPage boardsPage = new BoardsPage(getDriver());
        boardsPage.createNewBoard(board);

        Assert.assertTrue(boardsPage.isBtnCreateNotClickable());
    }

    @Test(dataProvider = "newBoardDP", dataProviderClass = DataProviderBoard.class)
    public void createBoardPositiveWithDP(Board board) {

        BoardsPage boardsPage = new BoardsPage(getDriver());
        boardsPage.createNewBoard(board);
        boardsPage.clickBtnCreate();

        Assert.assertTrue(new MyBoardPage(getDriver()).validateBoardName(board.getBoardTitle()));
    }

    @Test(dataProvider = "newBoardDPFromFile", dataProviderClass = DataProviderBoard.class)
    public void createBoardPositiveWithDPFromFile(Board board) {

        BoardsPage boardsPage = new BoardsPage(getDriver());
        boardsPage.createNewBoard(board);
        boardsPage.clickBtnCreate();

        Assert.assertTrue(new MyBoardPage(getDriver()).validateBoardName(board.getBoardTitle()));
    }
}
