package base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.*;

public class BaseTest {

    protected WebDriver driver;

    // Setting up the webdriver for chrome browser
    @BeforeMethod
    public void setup() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://wordpress.org/");
        System.out.println("Page Title: " + driver.getTitle());
    }

    // Closing the web page
    @AfterMethod
    public void tearDown() {
        driver.quit();
    }
}