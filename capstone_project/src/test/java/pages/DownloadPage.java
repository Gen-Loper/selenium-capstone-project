package pages;

import org.openqa.selenium.*;

public class DownloadPage {

    WebDriver driver;
    By heading = By.xpath("//h1");

    public DownloadPage(WebDriver driver) {
        this.driver = driver;
    }

    public String getHeadingText() {
        return driver.findElement(heading).getText();
    }
}