package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import utils.MethodHandles;

public class CreateAccountPage extends MethodHandles {

    public CreateAccountPage(WebDriver driver) {
        super(driver);
    }

    private final By firstName = By.cssSelector("input#firstname");

    private final By lastName = By.cssSelector("input#lastname");

    private final By email = By.cssSelector("input#email_address");

    private final By password = By.cssSelector("input#password");

    private final By passwordConfirmation = By.cssSelector("input#password-confirmation");

    private final By createAnAccountButton = By.cssSelector("button[type='submit'].primary");

    public void insertFirstName(String text){
        sendKeys(firstName, 5,text);
    }

    public void insertLastName(String text){
        sendKeys(lastName, 5,text);
    }

    public void insertEmail(String text){
        sendKeys(email, 5,text);
    }

    public void insertPassword(String text){
        sendKeys(password, 5,text);
    }

    public void insertPasswordConfirmation(String text){
        sendKeys(passwordConfirmation, 5,text);
    }

    public MyAccountPage clickOnCreateAnAccountButton(){
        click(createAnAccountButton, 5);
        return new MyAccountPage(driver);
    }

}
