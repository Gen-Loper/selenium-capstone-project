package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.*;
import java.time.Duration;

public class HomePage {

    WebDriver driver;

    By downloadExtend = By.xpath("//span[normalize-space()='Extend']");
    By getWordPress = By.linkText("Get WordPress");
    By community = By.linkText("Community");

    public HomePage(WebDriver driver) {
        this.driver = driver;
    }

    
    public void clickGetWordPress() {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        WebElement menu = wait.until(
            ExpectedConditions.visibilityOfElementLocated(downloadExtend)
        );

        Actions act = new Actions(driver);
        act.moveToElement(menu).perform();

        wait.until(ExpectedConditions.elementToBeClickable(getWordPress)).click();
    }

    public void clickCommunity() {
        driver.findElement(community).click();
    }
}