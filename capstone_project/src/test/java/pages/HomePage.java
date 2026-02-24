package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.*;
import java.time.Duration;

public class HomePage {

    WebDriver driver;

    By downloadMenu = By.linkText("Extend");
    By getWordPress = By.linkText("Get WordPress");
    By community = By.linkText("Community");
    By photoDirectory = By.linkText("Photo Directory");

    public HomePage(WebDriver driver) {
        this.driver = driver;
    }

    public String getTitle() {
        return driver.getTitle();
    }

    public void clickGetWordPress() {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        WebElement menu = wait.until(
                ExpectedConditions.visibilityOfElementLocated(downloadMenu)
        );

        Actions action = new Actions(driver);
        action.moveToElement(menu).perform();

        wait.until(ExpectedConditions.elementToBeClickable(getWordPress)).click();
    }

    public void clickCommunityPhoto() {
        driver.findElement(community).click();
        driver.findElement(photoDirectory).click();
    }
}