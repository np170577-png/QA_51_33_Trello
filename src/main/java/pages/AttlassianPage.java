package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.pagefactory.AjaxElementLocatorFactory;

import java.io.File;

public class AttlassianPage extends BasePage {
    public AttlassianPage(WebDriver driver) {
        PageFactory.initElements(new AjaxElementLocatorFactory
                (driver, 10), this);
    }

    @FindBy(xpath = "//button=[@testid='profile-avatar-dropdown-trigger]")
    WebElement btnAvatar;

    @FindBy(xpath = "//div[@data-test-selector='profile-hover-info']")
    WebElement divProfilePhoto;

    @FindBy(xpath = "//span[text()='Change profile photo']")
    WebElement btnChangeProfilePhoto;

    @FindBy(xpath = "//input[@data-testid='image-navigator-input-file']")
    WebElement inputUploadPhoto;

    @FindBy(xpath = "//button[@type='submit']")
    WebElement btnUploadPhotoSubmit;

    @FindBy(xpath = "//span[text()='Avatar added']")
    WebElement avatarMessageUpload;

    @FindBy(xpath = "//span[text()='Upload a photo or select from some default options']")
    WebElement avatarWrongMessage;

    public void changePhotoInMyAvatar(String fileName) {
       // clickWait(btnAvatar);
        Actions actions = new Actions(driver);
        actions.moveToElement(divProfilePhoto).pause(3000).click().perform();
        clickWait(btnChangeProfilePhoto);
        File photo = new File(fileName);
        inputUploadPhoto.sendKeys(photo.getAbsolutePath());
        clickWait(btnUploadPhotoSubmit);
    }

    public boolean validateMessage(String text){
        return isTextElementPresent(avatarMessageUpload, text);
    }

    public boolean validateWrongMessage(String text){
        return isTextElementPresent(avatarWrongMessage, text);
    }
}
