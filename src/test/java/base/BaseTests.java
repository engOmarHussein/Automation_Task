package base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import pages.HomePage;

public class BaseTests {

    protected WebDriver driver;

    protected HomePage homePage;

    @BeforeClass
    public void setUp(){

        ChromeOptions options = new ChromeOptions();
        // Use your actual Chrome user profile
        options.addArguments("user-data-dir=C:/TestProfiles/Chrome");
        options.addArguments("profile-directory=Profile 1");
        // Optional: Hide "Chrome is being controlled" banner
        options.setExperimentalOption("excludeSwitches", java.util.List.of("enable-automation"));

        driver =  new ChromeDriver(options);
        driver.manage().window().maximize();
        homePage = new HomePage(driver);


    }

    @BeforeMethod
    public void goHome(){
        driver.get("https://magento.softwaretestingboard.com/");
    }

    @AfterClass
    public void tearDown(){
//        if (driver != null){
            driver.quit();
//        }
    }
}
