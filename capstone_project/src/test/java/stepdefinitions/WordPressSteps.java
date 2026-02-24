package stepdefinitions;

import base.BaseTest;
import pages.*;
import io.cucumber.java.en.*;
import org.testng.Assert;

public class WordPressSteps extends BaseTest {

    HomePage home;
    DownloadPage download;
    CommunityPage community;

    @Given("User launches WordPress website")
    public void launchSite() {
        setup();
        home = new HomePage(driver);
    }

    @Then("User should verify page title")
    public void verifyTitle() {
        Assert.assertTrue(home.getTitle().contains("WordPress"));
    }

    @When("User mouse over Download & Extend and click Get WordPress")
    public void clickDownload() {
        home.clickGetWordPress();
        download = new DownloadPage(driver);
    }

    @Then("User should see {string} text in middle of page")
    public void verifyHeading(String text) {
        Assert.assertEquals(download.getHeadingText(), text);
    }

    @When("User clicks Community and Photo Directory")
    public void clickPhotoDirectory() {
        home.clickCommunityPhoto();
        community = new CommunityPage(driver);
    }

    @When("User searches picture with {string}")
    public void searchPicture(String name) {
        community.searchPicture(name);
    }

    @Then("User should see pictures displayed")
    public void verifyPictures() {
        Assert.assertTrue(community.getPictureCount() > 0);
        tearDown();
    }
}