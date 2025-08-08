package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import utils.MethodHandles;

import java.util.List;

public class HomePage extends MethodHandles {

    public HomePage(WebDriver driver) {
        super(driver);
    }

    private final By createAnAccount = By.partialLinkText("Create an Account");

    private final By signIn = By.partialLinkText("Sign In");

    private final By productTiles = By.cssSelector(".product-item");

    private final By comparisonList = By.linkText("comparison list");

    public CreateAccountPage clickOnCreateAnAccount(){
        click(createAnAccount, 10);
        return new CreateAccountPage(driver);
    }

    public SignInPage clickOnSignInButton(){
        click(signIn, 10);
        return new SignInPage(driver);
    }

    public ComparisonListPage clickOnComparisonListButton(){
        click(comparisonList, 10);
        return new ComparisonListPage(driver);
    }

    public HomePage addItemToCompareList(int itemNo) {
        List<WebElement> tiles = findElements(productTiles, 10);
        if (itemNo < 0 || itemNo >= tiles.size()) {
            throw new IllegalArgumentException("Invalid item Index: " + itemNo);
        }

        WebElement targetTile = tiles.get(itemNo);
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", targetTile);
        new Actions(driver).moveToElement(targetTile).perform();

        By compareButtonLocator = By.cssSelector("a.action.tocompare");
        WebElement compareBtn = explicitWait(targetTile, compareButtonLocator, 5);

        try {
            compareBtn.click();
        } catch (ElementClickInterceptedException e) {
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", compareBtn);
        }

        return this;
    }

}