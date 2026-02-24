package pages;

import org.openqa.selenium.*;

public class CommunityPage {

    WebDriver driver;

    By searchBox = By.id("wp-block-search__input-8");
  //a/div/figure/img
    By pictures = By.xpath("//*[@id=\"wp--skip-link--target\"]/div/div[1]/div[2]");

    public CommunityPage(WebDriver driver) {
        this.driver = driver;
    }

    public void searchPicture(String keyword) {
        driver.findElement(searchBox).sendKeys(keyword + Keys.ENTER);
    }

    public int getPictureCount() {
        return driver.findElements(pictures).size();
    }
}


