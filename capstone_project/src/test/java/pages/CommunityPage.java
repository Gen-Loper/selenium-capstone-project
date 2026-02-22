package pages;

import org.openqa.selenium.*;

public class CommunityPage {

    WebDriver driver;

    By photoDirectory = By.linkText("Photo Directory");
    By searchBox = By.cssSelector("button[aria-label='Open Search']");

    public CommunityPage(WebDriver driver) {
        this.driver = driver;
    }

    public void clickPhotoDirectory() {
        driver.findElement(photoDirectory).click();
    }

    public void searchPhoto(String name) {
        driver.findElement(searchBox).sendKeys(name + Keys.ENTER);
    }
}