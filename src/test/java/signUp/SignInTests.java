package signUp;

import base.BaseTests;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.ComparisonListPage;
import pages.HomePage;
import pages.SignInPage;

public class SignInTests extends BaseTests {

    @Test
    public void successfulSignInAndCompareTest(){
        SignInPage signInPage = homePage.clickOnSignInButton();
        signInPage.insertEmail("omarhussein5@gmail.com");
        signInPage.insertPassword("P@ssW0rd");
        HomePage homePage1 = signInPage.clickOnSignInButton();
        homePage1.addItemToCompareList(1).addItemToCompareList(4);
        ComparisonListPage comparisonListPage = homePage1.clickOnComparisonListButton();
        String actualResult = comparisonListPage.getItemCount();
        String expectedResult = "2 items";
        Assert.assertTrue(actualResult.contains(expectedResult));
    }


}
