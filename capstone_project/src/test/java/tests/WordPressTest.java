package tests;

import base.BaseTest;
import pages.*;
import org.testng.Assert;
import org.testng.annotations.Test;

public class WordPressTest extends BaseTest {

    @Test
    public void verifyWordPressFlow() {

        HomePage home = new HomePage(driver);
        home.clickGetWordPress();

        DownloadPage download = new DownloadPage(driver);
        Assert.assertEquals(download.getHeadingText(), "Get WordPress");

        home.clickCommunity();

        CommunityPage community = new CommunityPage(driver);
        community.clickPhotoDirectory();
        community.searchPhoto("nature");
    }
}