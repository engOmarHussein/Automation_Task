package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import utils.MethodHandles;

public class MyAccountPage extends MethodHandles {

    public MyAccountPage(WebDriver driver) {
        super(driver);
    }

    private final By welcomeMessage = By.cssSelector("span.logged-in");

    private final By homePageLogo = By.cssSelector("a.logo");

    public String getWelcomeMessage(){
        return getText(welcomeMessage, 5).trim();
    }

    public HomePage clickOnHomePageLogo(){
        click(homePageLogo, 5);
        return new HomePage(driver);
    }
}
