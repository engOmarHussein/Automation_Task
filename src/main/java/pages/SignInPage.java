package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import utils.MethodHandles;

public class SignInPage extends MethodHandles {


    public SignInPage(WebDriver driver) {
        super(driver);
    }

    private final By email = By.name("login[username]");

    private final By password = By.name("login[password]");

    private final By signInButton = By.name("send");

    public void insertEmail(String text){
        sendKeys(email, 10,text);
    }

    public void insertPassword(String text){
        sendKeys(password, 5,text);
    }

    public HomePage clickOnSignInButton() {
        click(signInButton, 10);
        return new HomePage(driver);
    }
}
